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

package net.reini.autoclose;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.fail;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoSettings;

@MockitoSettings
class CloserTest {
  @Mock AutoCloseable closeable1;
  @Mock AutoCloseable closeable2;
  @Mock AutoCloseable closeable3;

  @AfterEach
  void verifyMocks() {
    verifyNoMoreInteractions(closeable1, closeable2, closeable3);
  }

  @Test
  void closeAllWithoutError() throws Exception {
    Closer.close(closeable1, closeable2, closeable3);

    InOrder inOrder = inOrder(closeable1, closeable2, closeable3);
    inOrder.verify(closeable3).close();
    inOrder.verify(closeable2).close();
    inOrder.verify(closeable1).close();
  }

  @Test
  void closeAllWithErrorOnFirst() throws Exception {
    Exception expected = new Exception("error1");
    doThrow(expected).when(closeable3).close();

    try {
      Closer.close(closeable1, closeable2, closeable3);
      fail("exception expected");
    } catch (Exception e) {
      assertThat(e).isEqualTo(expected);
    }

    InOrder inOrder = inOrder(closeable1, closeable2, closeable3);
    inOrder.verify(closeable3).close();
    inOrder.verify(closeable2).close();
    inOrder.verify(closeable1).close();
  }

  @Test
  void closeAllWithErrorOnSubsequent() throws Exception {
    Closer.close(closeable1, closeable2, closeable3);

    InOrder inOrder = inOrder(closeable1, closeable2, closeable3);
    inOrder.verify(closeable3).close();
    inOrder.verify(closeable2).close();
    inOrder.verify(closeable1).close();
  }
}
