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

package net.reini.cdi.se;

import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

import org.eclipse.microprofile.metrics.annotation.Timed;
import org.slf4j.Logger;

/** Dependent scoped bean demonstrating constructor injection and interceptor checks. */
@Check(user = "a")
@Dependent
public class SimpleBean {
  private final Logger logger;
  private final TestData data;

  /**
   * Constructs the bean with the injected logger and test data.
   *
   * @param logger the logger to use
   * @param data the test data to use
   */
  @Timed
  @Inject
  public SimpleBean(Logger logger, TestData data) {
    this.logger = logger;
    this.data = data;
  }

  /** Performs a sample operation. */
  @Timed
  public void doSomething() {
    logger.info("doSomething");
  }

  /** Called before the bean is destroyed. */
  @PreDestroy
  public void preDestroy() {
    logger.info("preDestroy() {}", data);
  }
}
