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

import java.awt.Button;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Panel;
import java.awt.TextArea;

import io.github.astrapi69.layout.LayoutExtensions;
import lombok.Getter;

/**
 * Panel for a number keypad.
 *
 * @author Asterios Raptis
 */
public class KeyPadPanel extends Panel
{

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -1L;

	/**
	 * The button for the digit 0
	 *
	 * @return the button for the digit 0
	 */
	@Getter
	private Button button0;

	/**
	 * The button for the digit 1
	 *
	 * @return the button for the digit 1
	 */
	@Getter
	private Button button1;

	/**
	 * The button for the digit 2
	 *
	 * @return the button for the digit 2
	 */
	@Getter
	private Button button2;

	/**
	 * The button for the digit 3
	 *
	 * @return the button for the digit 3
	 */
	@Getter
	private Button button3;

	/**
	 * The button for the digit 4
	 *
	 * @return the button for the digit 4
	 */
	@Getter
	private Button button4;

	/**
	 * The button for the digit 5
	 *
	 * @return the button for the digit 5
	 */
	@Getter
	private Button button5;

	/**
	 * The button for the digit 6
	 *
	 * @return the button for the digit 6
	 */
	@Getter
	private Button button6;

	/**
	 * The button for the digit 7
	 *
	 * @return the button for the digit 7
	 */
	@Getter
	private Button button7;

	/**
	 * The button for the digit 8
	 *
	 * @return the button for the digit 8
	 */
	@Getter
	private Button button8;

	/**
	 * The button for the digit 9
	 *
	 * @return the button for the digit 9
	 */
	@Getter
	private Button button9;

	/**
	 * The cancel button, labelled "A"
	 *
	 * @return the cancel button, labelled "A"
	 */
	@Getter
	private Button buttonCancel;

	/**
	 * The enter button, labelled "E"
	 *
	 * @return the enter button, labelled "E"
	 */
	@Getter
	private Button buttonEnter;

	/**
	 * The minus button
	 *
	 * @return the minus button
	 */
	@Getter
	private Button buttonMinus;

	/**
	 * The plus button
	 *
	 * @return the plus button
	 */
	@Getter
	private Button buttonPlus;

	/**
	 * The button that reverses an entry, labelled "ST"
	 *
	 * @return the button that reverses an entry, labelled "ST"
	 */
	@Getter
	private Button buttonStorno;

	/**
	 * The table button, labelled "T"
	 *
	 * @return the table button, labelled "T"
	 */
	@Getter
	private Button buttonTable;

	/**
	 * The read-only text area that shows the entered digits
	 *
	 * @return the read-only text area that shows the entered digits
	 */
	@Getter
	private TextArea textAreaDisplay;

	/**
	 * Instantiates a new {@link KeyPadPanel} with its display and its buttons
	 */
	public KeyPadPanel()
	{
		initialize();
	}

	private void initialize()
	{
		textAreaDisplay = new TextArea("", 2, 5, TextArea.SCROLLBARS_VERTICAL_ONLY);
		textAreaDisplay.setBounds(0, 0, 200, 40);
		textAreaDisplay.setEditable(false);

		initializeButtons();

		initializeLayout();
	}

	/**
	 * Initialize a button.
	 *
	 * @param button
	 *            the button
	 * @param foreground
	 *            the foreground
	 * @param background
	 *            the background
	 */
	protected void initializeButton(final Button button, final Color foreground,
		final Color background)
	{
		button.setForeground(foreground);
		button.setBackground(background);
	}

	/**
	 * Initialize the buttons.
	 */
	private void initializeButtons()
	{
		initializeButton(button1 = new Button("1"), Color.black, Color.lightGray);
		initializeButton(button2 = new Button("2"), Color.black, Color.lightGray);
		initializeButton(button3 = new Button("3"), Color.black, Color.lightGray);
		initializeButton(button4 = new Button("4"), Color.black, Color.lightGray);
		initializeButton(button5 = new Button("5"), Color.black, Color.lightGray);
		initializeButton(button6 = new Button("6"), Color.black, Color.lightGray);
		initializeButton(button7 = new Button("7"), Color.black, Color.lightGray);
		initializeButton(button8 = new Button("8"), Color.black, Color.lightGray);
		initializeButton(button9 = new Button("9"), Color.black, Color.lightGray);
		initializeButton(button0 = new Button("0"), Color.black, Color.lightGray);
		initializeButton(buttonCancel = new Button("A"), Color.black, Color.lightGray);
		initializeButton(buttonTable = new Button("T"), Color.black, Color.lightGray);
		initializeButton(buttonEnter = new Button("E"), Color.black, Color.lightGray);
		initializeButton(buttonMinus = new Button("-"), Color.black, Color.lightGray);
		initializeButton(buttonPlus = new Button("+"), Color.black, Color.lightGray);
		initializeButton(buttonStorno = new Button("ST"), Color.black, Color.lightGray);
	}

	/**
	 * Initialize layout.
	 */
	private void initializeLayout()
	{
		final GridBagLayout gbl = new GridBagLayout();
		final GridBagConstraints gbc = new GridBagConstraints();
		this.setLayout(gbl);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.CENTER, GridBagConstraints.BOTH,
			new Insets(2, 2, 2, 2), 0, 0, GridBagConstraints.REMAINDER, 1, 0, 0, 1, 1,
			textAreaDisplay, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 1, 1, 1, 100, 100, button1, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 1, 1, 1, 1, 100, 100, button2, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 2, 1, 1, 1, 100, 100, button3, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 3, 1, 1, 1, 100, 100, buttonTable,
			this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 2, 1, 1, 100, 100, button4, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 1, 2, 1, 1, 100, 100, button5, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 2, 2, 1, 1, 100, 100, button6, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 3, 2, 1, 1, 100, 100, buttonCancel,
			this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 3, 1, 1, 100, 100, button7, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 1, 3, 1, 1, 100, 100, button8, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 2, 3, 1, 1, 100, 100, button9, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 3, 3, 1, 1, 100, 100, buttonStorno,
			this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 4, 1, 1, 100, 100, buttonPlus,
			this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 1, 4, 1, 1, 100, 100, button0, this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 2, 4, 1, 1, 100, 100, buttonMinus,
			this);

		LayoutExtensions.addComponent(gbl, gbc, GridBagConstraints.NORTHWEST,
			GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 3, 4, 1, 1, 100, 100, buttonEnter,
			this);

	}

}
