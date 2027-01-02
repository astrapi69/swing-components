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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeFalse;

import java.awt.Button;
import java.awt.GraphicsEnvironment;
import java.awt.event.ActionEvent;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The unit test class for the class {@link KeypadController}
 */
class KeypadControllerTest
{

	private KeyPadPanel keypad;

	@BeforeEach
	void aKeypad()
	{
		assumeFalse(GraphicsEnvironment.isHeadless(), "needs a display");
		keypad = new KeypadView(new KeypadController()).getComponent();
	}

	@Test
	void everyDigitIsAppendedToTheDisplay_andNothingIsPrinted()
	{
		String printed = printedWhilePressing(keypad.getButton1(), keypad.getButton2(),
			keypad.getButton3(), keypad.getButton4(), keypad.getButton5(), keypad.getButton6(),
			keypad.getButton7(), keypad.getButton8(), keypad.getButton9(), keypad.getButton0());

		assertEquals("1234567890", keypad.getTextAreaDisplay().getText());
		assertEquals("", printed);
	}

	@Test
	void aButtonWithoutADigitLeavesTheDisplayAsItIs_andNothingIsPrinted()
	{
		String printed = printedWhilePressing(keypad.getButton7(), keypad.getButtonCancel(),
			keypad.getButtonEnter(), keypad.getButtonMinus(), keypad.getButtonPlus(),
			keypad.getButtonStorno(), keypad.getButtonTable());

		assertEquals("7", keypad.getTextAreaDisplay().getText());
		assertEquals("", printed);
	}

	private static String printedWhilePressing(final Button... buttons)
	{
		PrintStream console = System.out;
		ByteArrayOutputStream printed = new ByteArrayOutputStream();
		System.setOut(new PrintStream(printed, true, StandardCharsets.UTF_8));
		try
		{
			Stream.of(buttons).forEach(button -> button.getActionListeners()[0].actionPerformed(
				new ActionEvent(button, ActionEvent.ACTION_PERFORMED, button.getLabel())));
		}
		finally
		{
			System.setOut(console);
		}
		return printed.toString(StandardCharsets.UTF_8);
	}
}
