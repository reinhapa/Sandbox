/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2016, 2026 Patrick Reinhart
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

package net.reini.cdi.se.simple;

import java.lang.annotation.Annotation;
import java.util.List;

import jakarta.enterprise.inject.Instance;

/** Describes a CDI bean marked with {@code @Startup} that should be eagerly instantiated. */
public final class StartupBean {
  private final Class<?> javaClass;
  private final List<Annotation> annotations;

  /**
   * Creates a new startup bean descriptor.
   *
   * @param javaClass the bean's class
   * @param annotations the bean's qualifier annotations
   * @return a new startup bean descriptor
   */
  public static StartupBean create(Class<?> javaClass, List<Annotation> annotations) {
    return new StartupBean(javaClass, annotations);
  }

  private StartupBean(Class<?> javaClass, List<Annotation> annotations) {
    this.javaClass = javaClass;
    this.annotations = annotations;
  }

  /**
   * Resolves and starts the described bean from the given CDI instance.
   *
   * @param cdi the CDI instance to resolve the bean from
   */
  public void start(Instance<Object> cdi) {
    cdi.select(javaClass, annotations.toArray(Annotation[]::new)).get().toString();
  }

  @Override
  public String toString() {
    return String.format("%s %s", javaClass.getName(), annotations);
  }
}
