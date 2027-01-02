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
package io.github.astrapi69.swing.panel.keypad;

import java.awt.event.ActionEvent;
import java.util.List;

import io.github.astrapi69.mvc.controller.AbstractGenericController;

/**
 * The class {@link KeypadController} appends the digit of a pressed button to the display of the
 * keypad
 */
public class KeypadController extends AbstractGenericController<KeypadModel<?>, KeypadView>
{

	KeyPadPanel keyPadPanel = null;

	/**
	 * Instantiates a new {@link KeypadController}
	 */
	public KeypadController()
	{
		super();
	}

	/**
	 * Gets the panel of the view
	 *
	 * @return the panel of the view
	 */
	public KeyPadPanel getKeyPadPanel()
	{
		return getKeypadView().getComponent();
	}

	/**
	 * Gets the view of this controller
	 *
	 * @return the view of this controller
	 */
	public KeypadView getKeypadView()
	{
		return getView();
	}

	/**
	 * Appends the digit of the pressed button to the display. A button without a digit does nothing
	 * here
	 *
	 * @param actionEvent
	 *            the event of the pressed button
	 */
	@Override
	public void process(final ActionEvent actionEvent)
	{
		if (null == keyPadPanel)
		{
			keyPadPanel = getKeyPadPanel();
		}
		int digit = List.of(keyPadPanel.getButton0(), keyPadPanel.getButton1(),
			keyPadPanel.getButton2(), keyPadPanel.getButton3(), keyPadPanel.getButton4(),
			keyPadPanel.getButton5(), keyPadPanel.getButton6(), keyPadPanel.getButton7(),
			keyPadPanel.getButton8(), keyPadPanel.getButton9()).indexOf(actionEvent.getSource());
		if (0 <= digit)
		{
			keyPadPanel.getTextAreaDisplay().append(String.valueOf(digit));
		}
	}

}
