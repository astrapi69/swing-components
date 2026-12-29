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
package io.github.astrapi69.swing.panel.field;

import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;

import io.github.astrapi69.swing.base.BasePanel;
import lombok.Getter;

/**
 * The class {@link FieldPanel} for create a new field.
 *
 * @param <T>
 *            the generic type of the types to choose from
 */
public abstract class FieldPanel<T> extends BasePanel<T>
{

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;


	/**
	 * The combo box with the types to choose from
	 *
	 * @return the combo box with the types to choose from
	 */
	@Getter
	private JComboBox<T> dropDownType;

	/**
	 * The label of the text field for the name
	 *
	 * @return the label of the text field for the name
	 */
	@Getter
	private JLabel lblFieldName;

	/**
	 * The label of the combo box
	 *
	 * @return the label of the combo box
	 */
	@Getter
	private JLabel lblType;

	/**
	 * The text field for the name
	 *
	 * @return the text field for the name
	 */
	@Getter
	private JTextField txtFieldName;


	/**
	 * Instantiates a new {@link FieldPanel}.
	 */
	public FieldPanel()
	{
	}

	/**
	 * Factory method that creates the model of the combo box with the types to choose from
	 *
	 * @return the new {@link DefaultComboBoxModel}
	 */
	protected abstract DefaultComboBoxModel<T> newTypeModel();

	@Override
	protected void onInitializeComponents()
	{
		txtFieldName = new JTextField();
		lblFieldName = new JLabel();
		lblType = new JLabel();
		dropDownType = new JComboBox<>();

		txtFieldName.setToolTipText("Enter a name");

		lblFieldName.setText("Field Name");

		lblType.setText("Type");

		dropDownType.setModel(newTypeModel());
	}

	@Override
	protected void onInitializeLayout()
	{
		final GroupLayout layout = new GroupLayout(this);
		this.setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
			.addGroup(layout.createSequentialGroup().addGap(18, 18, 18)
				.addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
					.addComponent(txtFieldName)
					.addComponent(lblFieldName, GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
				.addGap(18, 18, 18)
				.addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
					.addComponent(dropDownType, 0, 168, Short.MAX_VALUE).addComponent(lblType,
						GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
				.addContainerGap(19, Short.MAX_VALUE)));
		layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
			.addGroup(layout.createSequentialGroup().addGap(17, 17, 17)
				.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
					.addComponent(lblFieldName).addComponent(lblType))
				.addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
				.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
					.addComponent(txtFieldName, GroupLayout.PREFERRED_SIZE,
						GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addComponent(dropDownType, GroupLayout.PREFERRED_SIZE,
						GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
				.addContainerGap(23, Short.MAX_VALUE)));
	}

}
