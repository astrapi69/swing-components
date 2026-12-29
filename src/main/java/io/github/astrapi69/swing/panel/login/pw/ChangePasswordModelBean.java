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
package io.github.astrapi69.swing.panel.login.pw;

import java.io.Serializable;
import java.util.Objects;

/**
 * The Class {@link ChangePasswordModelBean} captures the data for change the password of a user.
 * <p>
 * Written out from what Lombok generated, so that every member carries its Javadoc
 *
 * @author Asterios Raptis
 */
public class ChangePasswordModelBean implements Serializable
{

	/** The serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The current password of the user. */
	private String currentPassword = "";

	/** The new password of the user. */
	private String newPassword = "";

	/** The repeated new password of the user. */
	private String repeatNewPassword = "";

	/** The name of the user. */
	private String username = "";

	/**
	 * Instantiates a new {@link ChangePasswordModelBean} with empty texts
	 */
	public ChangePasswordModelBean()
	{
	}

	/**
	 * Instantiates a new {@link ChangePasswordModelBean} with the given values
	 *
	 * @param currentPassword
	 *            the current password of the user
	 * @param newPassword
	 *            the new password of the user
	 * @param repeatNewPassword
	 *            the repeated new password of the user
	 * @param username
	 *            the name of the user
	 */
	public ChangePasswordModelBean(final String currentPassword, final String newPassword,
		final String repeatNewPassword, final String username)
	{
		this.currentPassword = currentPassword;
		this.newPassword = newPassword;
		this.repeatNewPassword = repeatNewPassword;
		this.username = username;
	}

	/**
	 * Creates a new builder that starts with the values of {@link #ChangePasswordModelBean()}
	 *
	 * @return the new builder
	 */
	public static ChangePasswordModelBean.ChangePasswordModelBeanBuilder builder()
	{
		return new ChangePasswordModelBean.ChangePasswordModelBeanBuilder();
	}

	/**
	 * Creates a new builder that starts with the values of this object
	 *
	 * @return the new builder
	 */
	public ChangePasswordModelBean.ChangePasswordModelBeanBuilder toBuilder()
	{
		return new ChangePasswordModelBean.ChangePasswordModelBeanBuilder()
			.currentPassword(this.currentPassword).newPassword(this.newPassword)
			.repeatNewPassword(this.repeatNewPassword).username(this.username);
	}

	/**
	 * Gets the current password of the user
	 *
	 * @return the current password of the user
	 */
	public String getCurrentPassword()
	{
		return this.currentPassword;
	}

	/**
	 * Gets the new password of the user
	 *
	 * @return the new password of the user
	 */
	public String getNewPassword()
	{
		return this.newPassword;
	}

	/**
	 * Gets the repeated new password of the user
	 *
	 * @return the repeated new password of the user
	 */
	public String getRepeatNewPassword()
	{
		return this.repeatNewPassword;
	}

	/**
	 * Gets the name of the user
	 *
	 * @return the name of the user
	 */
	public String getUsername()
	{
		return this.username;
	}

	/**
	 * Sets the current password of the user
	 *
	 * @param currentPassword
	 *            the current password of the user
	 */
	public void setCurrentPassword(final String currentPassword)
	{
		this.currentPassword = currentPassword;
	}

	/**
	 * Sets the new password of the user
	 *
	 * @param newPassword
	 *            the new password of the user
	 */
	public void setNewPassword(final String newPassword)
	{
		this.newPassword = newPassword;
	}

	/**
	 * Sets the repeated new password of the user
	 *
	 * @param repeatNewPassword
	 *            the repeated new password of the user
	 */
	public void setRepeatNewPassword(final String repeatNewPassword)
	{
		this.repeatNewPassword = repeatNewPassword;
	}

	/**
	 * Sets the name of the user
	 *
	 * @param username
	 *            the name of the user
	 */
	public void setUsername(final String username)
	{
		this.username = username;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean equals(final Object o)
	{
		if (o == this)
		{
			return true;
		}
		if (!(o instanceof ChangePasswordModelBean))
		{
			return false;
		}
		final ChangePasswordModelBean other = (ChangePasswordModelBean)o;
		return other.canEqual(this)
			&& Objects.equals(this.getCurrentPassword(), other.getCurrentPassword())
			&& Objects.equals(this.getNewPassword(), other.getNewPassword())
			&& Objects.equals(this.getRepeatNewPassword(), other.getRepeatNewPassword())
			&& Objects.equals(this.getUsername(), other.getUsername());
	}

	/**
	 * Tells whether the given object may be equal to this one: a subclass that adds state overrides
	 * it, so that {@link #equals(Object)} stays symmetric
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link ChangePasswordModelBean}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof ChangePasswordModelBean;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int hashCode()
	{
		final int prime = 59;
		int hash = 1;
		hash = hash * prime
			+ (this.getCurrentPassword() == null ? 43 : this.getCurrentPassword().hashCode());
		hash = hash * prime
			+ (this.getNewPassword() == null ? 43 : this.getNewPassword().hashCode());
		hash = hash * prime
			+ (this.getRepeatNewPassword() == null ? 43 : this.getRepeatNewPassword().hashCode());
		hash = hash * prime + (this.getUsername() == null ? 43 : this.getUsername().hashCode());
		return hash;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString()
	{
		return "ChangePasswordModelBean(currentPassword=" + this.getCurrentPassword()
			+ ", newPassword=" + this.getNewPassword() + ", repeatNewPassword="
			+ this.getRepeatNewPassword() + ", username=" + this.getUsername() + ")";
	}

	/**
	 * The builder of a {@link ChangePasswordModelBean}
	 */
	public static class ChangePasswordModelBeanBuilder
	{

		/** The current password of the user. */
		private String currentPassword = "";

		/** The new password of the user. */
		private String newPassword = "";

		/** The repeated new password of the user. */
		private String repeatNewPassword = "";

		/** The name of the user. */
		private String username = "";

		ChangePasswordModelBeanBuilder()
		{
		}

		/**
		 * Sets the current password of the user
		 *
		 * @param currentPassword
		 *            the current password of the user
		 * @return {@code this}
		 */
		public ChangePasswordModelBean.ChangePasswordModelBeanBuilder currentPassword(
			final String currentPassword)
		{
			this.currentPassword = currentPassword;
			return this;
		}

		/**
		 * Sets the new password of the user
		 *
		 * @param newPassword
		 *            the new password of the user
		 * @return {@code this}
		 */
		public ChangePasswordModelBean.ChangePasswordModelBeanBuilder newPassword(
			final String newPassword)
		{
			this.newPassword = newPassword;
			return this;
		}

		/**
		 * Sets the repeated new password of the user
		 *
		 * @param repeatNewPassword
		 *            the repeated new password of the user
		 * @return {@code this}
		 */
		public ChangePasswordModelBean.ChangePasswordModelBeanBuilder repeatNewPassword(
			final String repeatNewPassword)
		{
			this.repeatNewPassword = repeatNewPassword;
			return this;
		}

		/**
		 * Sets the name of the user
		 *
		 * @param username
		 *            the name of the user
		 * @return {@code this}
		 */
		public ChangePasswordModelBean.ChangePasswordModelBeanBuilder username(
			final String username)
		{
			this.username = username;
			return this;
		}

		/**
		 * Builds a new {@link ChangePasswordModelBean} with the values of this builder
		 *
		 * @return the new {@link ChangePasswordModelBean}
		 */
		public ChangePasswordModelBean build()
		{
			return new ChangePasswordModelBean(this.currentPassword, this.newPassword,
				this.repeatNewPassword, this.username);
		}

		/**
		 * {@inheritDoc}
		 */
		@Override
		public String toString()
		{
			return "ChangePasswordModelBean.ChangePasswordModelBeanBuilder(currentPassword="
				+ this.currentPassword + ", newPassword=" + this.newPassword
				+ ", repeatNewPassword=" + this.repeatNewPassword + ", username=" + this.username
				+ ")";
		}
	}
}
