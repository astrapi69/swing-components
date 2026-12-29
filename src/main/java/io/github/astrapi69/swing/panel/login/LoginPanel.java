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

import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;

import lombok.Getter;
import lombok.Setter;

/**
 * The class {@link LoginPanel} asks for a username and a password
 */
@Getter
@Setter
public class LoginPanel extends JPanel
{

	private static final long serialVersionUID = -1773660900716220066L;

	/**
	 * The cancel button
	 *
	 * @param btnCancel
	 *            the cancel button
	 * @return the cancel button
	 */
	private JButton btnCancel;

	/**
	 * The login button
	 *
	 * @param btnLogin
	 *            the login button
	 * @return the login button
	 */
	private JButton btnLogin;

	/**
	 * The label of the password field
	 *
	 * @param lblPassword
	 *            the label of the password field
	 * @return the label of the password field
	 */
	private JLabel lblPassword;

	/**
	 * The label of the username field
	 *
	 * @param lblUsername
	 *            the label of the username field
	 * @return the label of the username field
	 */
	private JLabel lblUsername;

	/**
	 * The read-only text field for messages to the user
	 *
	 * @param txtInfo
	 *            the read-only text field for messages to the user
	 * @return the read-only text field for messages to the user
	 */
	private JTextField txtInfo;

	/**
	 * The password field
	 *
	 * @param txtPassword
	 *            the password field
	 * @return the password field
	 */
	private JPasswordField txtPassword;

	/**
	 * The username field
	 *
	 * @param txtUsername
	 *            the username field
	 * @return the username field
	 */
	private JTextField txtUsername;

	/**
	 * Instantiates a new {@link LoginPanel}
	 */
	public LoginPanel()
	{
		initComponents();
		initLayout();
	}

	private void initComponents()
	{

		lblUsername = new JLabel();
		txtUsername = new JTextField();
		lblPassword = new JLabel();
		txtPassword = new JPasswordField();
		btnLogin = new JButton();
		btnCancel = new JButton();
		txtInfo = new JTextField();

		lblUsername.setText("Username:");

		lblPassword.setText("Password:");

		btnLogin.setText("Login");

		btnCancel.setText("Cancel");

		txtInfo.setEditable(false);

	}

	private void initLayout()
	{
		final GroupLayout layout = new GroupLayout(this);
		this.setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
			.addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
				.addGap(23, 23, 23)
				.addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
					.addComponent(lblUsername, GroupLayout.PREFERRED_SIZE, 107,
						GroupLayout.PREFERRED_SIZE)
					.addComponent(lblPassword, GroupLayout.PREFERRED_SIZE, 89,
						GroupLayout.PREFERRED_SIZE))
				.addGap(32, 32, 32)
				.addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
					.addComponent(txtPassword, GroupLayout.Alignment.LEADING,
						GroupLayout.DEFAULT_SIZE, 191, Short.MAX_VALUE)
					.addComponent(txtUsername, GroupLayout.Alignment.LEADING,
						GroupLayout.DEFAULT_SIZE, 191, Short.MAX_VALUE)
					.addGroup(layout.createSequentialGroup()
						.addComponent(btnCancel, GroupLayout.DEFAULT_SIZE, 92, Short.MAX_VALUE)
						.addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(
							btnLogin, GroupLayout.PREFERRED_SIZE, 87, GroupLayout.PREFERRED_SIZE))
					.addComponent(txtInfo, GroupLayout.DEFAULT_SIZE, 191, Short.MAX_VALUE))
				.addGap(28, 28, 28)));
		layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
			.addGroup(layout.createSequentialGroup().addGap(32, 32, 32)
				.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
					.addComponent(txtUsername, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
						GroupLayout.PREFERRED_SIZE)
					.addComponent(lblUsername))
				.addGap(18, 18, 18)
				.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
					.addComponent(lblPassword).addComponent(txtPassword, GroupLayout.PREFERRED_SIZE,
						GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
				.addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
				.addComponent(txtInfo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
					GroupLayout.PREFERRED_SIZE)
				.addGap(9, 9, 9)
				.addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
					.addComponent(btnCancel).addComponent(btnLogin))
				.addContainerGap(27, Short.MAX_VALUE)));
	}

}
