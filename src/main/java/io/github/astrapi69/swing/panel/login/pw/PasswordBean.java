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
 * The Class {@link PasswordBean} captures the data for set the password.
 * <p>
 * Written out from what Lombok generated, so that every member carries its Javadoc
 *
 * @author Asterios Raptis
 */
public class PasswordBean implements Serializable
{

	/** The serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The password. */
	private String password;

	/** The repeated password. */
	private String repeatPassword;

	/**
	 * Instantiates a new {@link PasswordBean} without any values
	 */
	public PasswordBean()
	{
	}

	/**
	 * Instantiates a new {@link PasswordBean} with the given values
	 *
	 * @param password
	 *            the password
	 * @param repeatPassword
	 *            the repeated password
	 */
	public PasswordBean(final String password, final String repeatPassword)
	{
		this.password = password;
		this.repeatPassword = repeatPassword;
	}

	/**
	 * Creates a new builder that starts with the values of {@link #PasswordBean()}
	 *
	 * @return the new builder
	 */
	public static PasswordBean.PasswordBeanBuilder builder()
	{
		return new PasswordBean.PasswordBeanBuilder();
	}

	/**
	 * Creates a new builder that starts with the values of this object
	 *
	 * @return the new builder
	 */
	public PasswordBean.PasswordBeanBuilder toBuilder()
	{
		return new PasswordBean.PasswordBeanBuilder().password(this.password)
			.repeatPassword(this.repeatPassword);
	}

	/**
	 * Gets the password
	 *
	 * @return the password
	 */
	public String getPassword()
	{
		return this.password;
	}

	/**
	 * Gets the repeated password
	 *
	 * @return the repeated password
	 */
	public String getRepeatPassword()
	{
		return this.repeatPassword;
	}

	/**
	 * Sets the password
	 *
	 * @param password
	 *            the password
	 */
	public void setPassword(final String password)
	{
		this.password = password;
	}

	/**
	 * Sets the repeated password
	 *
	 * @param repeatPassword
	 *            the repeated password
	 */
	public void setRepeatPassword(final String repeatPassword)
	{
		this.repeatPassword = repeatPassword;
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
		if (!(o instanceof PasswordBean))
		{
			return false;
		}
		final PasswordBean other = (PasswordBean)o;
		return other.canEqual(this) && Objects.equals(this.getPassword(), other.getPassword())
			&& Objects.equals(this.getRepeatPassword(), other.getRepeatPassword());
	}

	/**
	 * Tells whether the given object may be equal to this one: a subclass that adds state overrides
	 * it, so that {@link #equals(Object)} stays symmetric
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link PasswordBean}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof PasswordBean;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int hashCode()
	{
		final int prime = 59;
		int hash = 1;
		hash = hash * prime + (this.getPassword() == null ? 43 : this.getPassword().hashCode());
		hash = hash * prime
			+ (this.getRepeatPassword() == null ? 43 : this.getRepeatPassword().hashCode());
		return hash;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString()
	{
		return "PasswordBean(password=" + this.getPassword() + ", repeatPassword="
			+ this.getRepeatPassword() + ")";
	}

	/**
	 * The builder of a {@link PasswordBean}
	 */
	public static class PasswordBeanBuilder
	{

		/** The password. */
		private String password;

		/** The repeated password. */
		private String repeatPassword;

		PasswordBeanBuilder()
		{
		}

		/**
		 * Sets the password
		 *
		 * @param password
		 *            the password
		 * @return {@code this}
		 */
		public PasswordBean.PasswordBeanBuilder password(final String password)
		{
			this.password = password;
			return this;
		}

		/**
		 * Sets the repeated password
		 *
		 * @param repeatPassword
		 *            the repeated password
		 * @return {@code this}
		 */
		public PasswordBean.PasswordBeanBuilder repeatPassword(final String repeatPassword)
		{
			this.repeatPassword = repeatPassword;
			return this;
		}

		/**
		 * Builds a new {@link PasswordBean} with the values of this builder
		 *
		 * @return the new {@link PasswordBean}
		 */
		public PasswordBean build()
		{
			return new PasswordBean(this.password, this.repeatPassword);
		}

		/**
		 * {@inheritDoc}
		 */
		@Override
		public String toString()
		{
			return "PasswordBean.PasswordBeanBuilder(password=" + this.password
				+ ", repeatPassword=" + this.repeatPassword + ")";
		}
	}
}
