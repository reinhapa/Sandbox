/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2026 Patrick Reinhart
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
 * associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute,
 * sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or
 * substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
 * NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM,
 * DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package net.reini.scripting.compiler;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import javax.tools.FileObject;
import javax.tools.ForwardingJavaFileManager;
import javax.tools.JavaFileManager;
import javax.tools.JavaFileObject;
import javax.tools.JavaFileObject.Kind;
import javax.tools.StandardLocation;

/**
 * A {@link JavaFileManager} that keeps compiled classes in memory instead of writing them to disk.
 */
final class InMemoryJavaFileManager extends ForwardingJavaFileManager<JavaFileManager> {
  private final Map<String, ByteArrayJavaClassFileObject> compiledClasses;

  InMemoryJavaFileManager(JavaFileManager fileManager) {
    super(Objects.requireNonNull(fileManager, "fileManager must not be null"));
    this.compiledClasses = new HashMap<>();
  }

  @Override
  public JavaFileObject getJavaFileForOutput(
      Location location, String className, Kind kind, FileObject sibling) throws IOException {
    if (kind != Kind.CLASS) {
      throw new UnsupportedOperationException("Only CLASS output is supported, got: " + kind);
    }
    ByteArrayJavaClassFileObject fileObject = new ByteArrayJavaClassFileObject(className);
    compiledClasses.put(className, fileObject);
    return fileObject;
  }

  @Override
  public FileObject getFileForOutput(
      Location location, String packageName, String relativeName, FileObject sibling)
      throws IOException {
    throw new UnsupportedOperationException("Only CLASS output is supported");
  }

  @Override
  public JavaFileObject getJavaFileForInput(Location location, String className, Kind kind)
      throws IOException {
    if (location == StandardLocation.CLASS_OUTPUT && kind == Kind.CLASS) {
      ByteArrayJavaClassFileObject fileObject = compiledClasses.get(className);
      if (fileObject != null) {
        return fileObject;
      }
    }
    return super.getJavaFileForInput(location, className, kind);
  }

  Map<String, byte[]> getAllByteCodes() {
    Map<String, byte[]> byteCodes = new HashMap<>();
    for (Map.Entry<String, ByteArrayJavaClassFileObject> entry : compiledClasses.entrySet()) {
      byteCodes.put(entry.getKey(), entry.getValue().getBytes());
    }
    return Collections.unmodifiableMap(byteCodes);
  }
}
