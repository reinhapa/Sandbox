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

package net.reini.rmi;

import java.io.Serial;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/** Remote implementation of {@link RemoteEchoService} delegating to an {@link EchoService}. */
public class RemoteEchoServiceImpl extends UnicastRemoteObject implements RemoteEchoService {
  @Serial private static final long serialVersionUID = 1L;

  private final EchoService echoDelegate;

  /**
   * Creates a new instance exporting it on an anonymous port.
   *
   * @param echoDelegate the delegate used to compute the echo result
   * @throws RemoteException if the object could not be exported
   */
  protected RemoteEchoServiceImpl(EchoService echoDelegate) throws RemoteException {
    super();
    this.echoDelegate = echoDelegate;
  }

  @Override
  public String echo(String input) {
    return echoDelegate.echo(input);
  }
}
