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
package io.github.astrapi69.swing.panel.network;

import java.io.Serializable;
import java.util.Objects;

/**
 * The class {@link NetworkSettingsModelBean}.
 * <p>
 * Written out from what Lombok generated, so that every member carries its Javadoc
 */
public class NetworkSettingsModelBean implements Serializable
{

	/** The serialVersionUID. */
	private static final long serialVersionUID = 3097232755356031060L;

	/** The host of the proxy. */
	private String host;

	/** The password for the proxy. */
	private String password;

	/** The port of the proxy. */
	private Integer port;

	/** The flag if a proxy is used. */
	private Boolean proxy;

	/** The flag if the proxy asks for an authentication. */
	private Boolean proxyAuthetication;

	/** The flag if the password should be remembered. */
	private Boolean rememberPassword;

	/** The flag if the proxy is a SOCKS proxy. */
	private Boolean socks;

	/** The username for the proxy. */
	private String username;

	/**
	 * Instantiates a new {@link NetworkSettingsModelBean} without any values
	 */
	public NetworkSettingsModelBean()
	{
	}

	/**
	 * Instantiates a new {@link NetworkSettingsModelBean} with the given values
	 *
	 * @param host
	 *            the host of the proxy
	 * @param password
	 *            the password for the proxy
	 * @param port
	 *            the port of the proxy
	 * @param proxy
	 *            the flag if a proxy is used
	 * @param proxyAuthetication
	 *            the flag if the proxy asks for an authentication
	 * @param rememberPassword
	 *            the flag if the password should be remembered
	 * @param socks
	 *            the flag if the proxy is a SOCKS proxy
	 * @param username
	 *            the username for the proxy
	 */
	public NetworkSettingsModelBean(final String host, final String password, final Integer port,
		final Boolean proxy, final Boolean proxyAuthetication, final Boolean rememberPassword,
		final Boolean socks, final String username)
	{
		this.host = host;
		this.password = password;
		this.port = port;
		this.proxy = proxy;
		this.proxyAuthetication = proxyAuthetication;
		this.rememberPassword = rememberPassword;
		this.socks = socks;
		this.username = username;
	}

	/**
	 * Creates a new builder that starts with the values of {@link #NetworkSettingsModelBean()}
	 *
	 * @return the new builder
	 */
	public static NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder builder()
	{
		return new NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder();
	}

	/**
	 * Creates a new builder that starts with the values of this object
	 *
	 * @return the new builder
	 */
	public NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder toBuilder()
	{
		return new NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder().host(this.host)
			.password(this.password).port(this.port).proxy(this.proxy)
			.proxyAuthetication(this.proxyAuthetication).rememberPassword(this.rememberPassword)
			.socks(this.socks).username(this.username);
	}

	/**
	 * Gets the host of the proxy
	 *
	 * @return the host of the proxy
	 */
	public String getHost()
	{
		return this.host;
	}

	/**
	 * Gets the password for the proxy
	 *
	 * @return the password for the proxy
	 */
	public String getPassword()
	{
		return this.password;
	}

	/**
	 * Gets the port of the proxy
	 *
	 * @return the port of the proxy
	 */
	public Integer getPort()
	{
		return this.port;
	}

	/**
	 * Gets the flag if a proxy is used
	 *
	 * @return the flag if a proxy is used
	 */
	public Boolean getProxy()
	{
		return this.proxy;
	}

	/**
	 * Gets the flag if the proxy asks for an authentication
	 *
	 * @return the flag if the proxy asks for an authentication
	 */
	public Boolean getProxyAuthetication()
	{
		return this.proxyAuthetication;
	}

	/**
	 * Gets the flag if the password should be remembered
	 *
	 * @return the flag if the password should be remembered
	 */
	public Boolean getRememberPassword()
	{
		return this.rememberPassword;
	}

	/**
	 * Gets the flag if the proxy is a SOCKS proxy
	 *
	 * @return the flag if the proxy is a SOCKS proxy
	 */
	public Boolean getSocks()
	{
		return this.socks;
	}

	/**
	 * Gets the username for the proxy
	 *
	 * @return the username for the proxy
	 */
	public String getUsername()
	{
		return this.username;
	}

	/**
	 * Sets the host of the proxy
	 *
	 * @param host
	 *            the host of the proxy
	 */
	public void setHost(final String host)
	{
		this.host = host;
	}

	/**
	 * Sets the password for the proxy
	 *
	 * @param password
	 *            the password for the proxy
	 */
	public void setPassword(final String password)
	{
		this.password = password;
	}

	/**
	 * Sets the port of the proxy
	 *
	 * @param port
	 *            the port of the proxy
	 */
	public void setPort(final Integer port)
	{
		this.port = port;
	}

	/**
	 * Sets the flag if a proxy is used
	 *
	 * @param proxy
	 *            the flag if a proxy is used
	 */
	public void setProxy(final Boolean proxy)
	{
		this.proxy = proxy;
	}

	/**
	 * Sets the flag if the proxy asks for an authentication
	 *
	 * @param proxyAuthetication
	 *            the flag if the proxy asks for an authentication
	 */
	public void setProxyAuthetication(final Boolean proxyAuthetication)
	{
		this.proxyAuthetication = proxyAuthetication;
	}

	/**
	 * Sets the flag if the password should be remembered
	 *
	 * @param rememberPassword
	 *            the flag if the password should be remembered
	 */
	public void setRememberPassword(final Boolean rememberPassword)
	{
		this.rememberPassword = rememberPassword;
	}

	/**
	 * Sets the flag if the proxy is a SOCKS proxy
	 *
	 * @param socks
	 *            the flag if the proxy is a SOCKS proxy
	 */
	public void setSocks(final Boolean socks)
	{
		this.socks = socks;
	}

	/**
	 * Sets the username for the proxy
	 *
	 * @param username
	 *            the username for the proxy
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
		if (!(o instanceof NetworkSettingsModelBean))
		{
			return false;
		}
		final NetworkSettingsModelBean other = (NetworkSettingsModelBean)o;
		return other.canEqual(this) && Objects.equals(this.getHost(), other.getHost())
			&& Objects.equals(this.getPassword(), other.getPassword())
			&& Objects.equals(this.getPort(), other.getPort())
			&& Objects.equals(this.getProxy(), other.getProxy())
			&& Objects.equals(this.getProxyAuthetication(), other.getProxyAuthetication())
			&& Objects.equals(this.getRememberPassword(), other.getRememberPassword())
			&& Objects.equals(this.getSocks(), other.getSocks())
			&& Objects.equals(this.getUsername(), other.getUsername());
	}

	/**
	 * Tells whether the given object may be equal to this one: a subclass that adds state overrides
	 * it, so that {@link #equals(Object)} stays symmetric
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link NetworkSettingsModelBean}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof NetworkSettingsModelBean;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int hashCode()
	{
		final int prime = 59;
		int hash = 1;
		hash = hash * prime + (this.getPort() == null ? 43 : this.getPort().hashCode());
		hash = hash * prime + (this.getProxy() == null ? 43 : this.getProxy().hashCode());
		hash = hash * prime
			+ (this.getProxyAuthetication() == null ? 43 : this.getProxyAuthetication().hashCode());
		hash = hash * prime
			+ (this.getRememberPassword() == null ? 43 : this.getRememberPassword().hashCode());
		hash = hash * prime + (this.getSocks() == null ? 43 : this.getSocks().hashCode());
		hash = hash * prime + (this.getHost() == null ? 43 : this.getHost().hashCode());
		hash = hash * prime + (this.getPassword() == null ? 43 : this.getPassword().hashCode());
		hash = hash * prime + (this.getUsername() == null ? 43 : this.getUsername().hashCode());
		return hash;
	}

	/**
	 * {@inheritDoc}
	 * <p>
	 * The password stays out of the text, which may end up in a log
	 */
	@Override
	public String toString()
	{
		return "NetworkSettingsModelBean(host=" + this.getHost() + ", port=" + this.getPort()
			+ ", proxy=" + this.getProxy() + ", proxyAuthetication=" + this.getProxyAuthetication()
			+ ", rememberPassword=" + this.getRememberPassword() + ", socks=" + this.getSocks()
			+ ", username=" + this.getUsername() + ")";
	}

	/**
	 * The builder of a {@link NetworkSettingsModelBean}
	 */
	public static class NetworkSettingsModelBeanBuilder
	{

		/** The host of the proxy. */
		private String host;

		/** The password for the proxy. */
		private String password;

		/** The port of the proxy. */
		private Integer port;

		/** The flag if a proxy is used. */
		private Boolean proxy;

		/** The flag if the proxy asks for an authentication. */
		private Boolean proxyAuthetication;

		/** The flag if the password should be remembered. */
		private Boolean rememberPassword;

		/** The flag if the proxy is a SOCKS proxy. */
		private Boolean socks;

		/** The username for the proxy. */
		private String username;

		NetworkSettingsModelBeanBuilder()
		{
		}

		/**
		 * Sets the host of the proxy
		 *
		 * @param host
		 *            the host of the proxy
		 * @return {@code this}
		 */
		public NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder host(final String host)
		{
			this.host = host;
			return this;
		}

		/**
		 * Sets the password for the proxy
		 *
		 * @param password
		 *            the password for the proxy
		 * @return {@code this}
		 */
		public NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder password(
			final String password)
		{
			this.password = password;
			return this;
		}

		/**
		 * Sets the port of the proxy
		 *
		 * @param port
		 *            the port of the proxy
		 * @return {@code this}
		 */
		public NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder port(final Integer port)
		{
			this.port = port;
			return this;
		}

		/**
		 * Sets the flag if a proxy is used
		 *
		 * @param proxy
		 *            the flag if a proxy is used
		 * @return {@code this}
		 */
		public NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder proxy(final Boolean proxy)
		{
			this.proxy = proxy;
			return this;
		}

		/**
		 * Sets the flag if the proxy asks for an authentication
		 *
		 * @param proxyAuthetication
		 *            the flag if the proxy asks for an authentication
		 * @return {@code this}
		 */
		public NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder proxyAuthetication(
			final Boolean proxyAuthetication)
		{
			this.proxyAuthetication = proxyAuthetication;
			return this;
		}

		/**
		 * Sets the flag if the password should be remembered
		 *
		 * @param rememberPassword
		 *            the flag if the password should be remembered
		 * @return {@code this}
		 */
		public NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder rememberPassword(
			final Boolean rememberPassword)
		{
			this.rememberPassword = rememberPassword;
			return this;
		}

		/**
		 * Sets the flag if the proxy is a SOCKS proxy
		 *
		 * @param socks
		 *            the flag if the proxy is a SOCKS proxy
		 * @return {@code this}
		 */
		public NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder socks(final Boolean socks)
		{
			this.socks = socks;
			return this;
		}

		/**
		 * Sets the username for the proxy
		 *
		 * @param username
		 *            the username for the proxy
		 * @return {@code this}
		 */
		public NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder username(
			final String username)
		{
			this.username = username;
			return this;
		}

		/**
		 * Builds a new {@link NetworkSettingsModelBean} with the values of this builder
		 *
		 * @return the new {@link NetworkSettingsModelBean}
		 */
		public NetworkSettingsModelBean build()
		{
			return new NetworkSettingsModelBean(this.host, this.password, this.port, this.proxy,
				this.proxyAuthetication, this.rememberPassword, this.socks, this.username);
		}

		/**
		 * {@inheritDoc}
		 * <p>
		 * The password stays out of the text, which may end up in a log
		 */
		@Override
		public String toString()
		{
			return "NetworkSettingsModelBean.NetworkSettingsModelBeanBuilder(host=" + this.host
				+ ", port=" + this.port + ", proxy=" + this.proxy + ", proxyAuthetication="
				+ this.proxyAuthetication + ", rememberPassword=" + this.rememberPassword
				+ ", socks=" + this.socks + ", username=" + this.username + ")";
		}
	}
}
