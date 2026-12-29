/**
 * The MIT License
 *
 * Copyright (C) 2015 Asterios Raptis
 *
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 *
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.swing.panel.login;

import io.github.astrapi69.mvc.view.AbstractGenericView;

/**
 * The class {@link LoginView} shows a {@link LoginPanel} and passes its two buttons on to its
 * controller
 */
public class LoginView extends AbstractGenericView<LoginController, LoginPanel>
{

	private LoginPanel loginPanel;

	/**
	 * Instantiates a new {@link LoginView} and sets it as the view of the given controller
	 *
	 * @param controller
	 *            the controller
	 */
	public LoginView(final LoginController controller)
	{
		super(controller);
		controller.setView(this);
	}

	@Override
	protected void initialize()
	{
		loginPanel = new LoginPanel();
		setComponent(loginPanel);
		loginPanel.getBtnCancel().addActionListener(getController());
		loginPanel.getBtnLogin().addActionListener(getController());
	}

}