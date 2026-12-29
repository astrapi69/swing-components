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
package io.github.astrapi69.swing.dependency;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilderFactory;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * Reads the POM this build publishes: iText is under the AGPL-3 and only
 * {@link io.github.astrapi69.swing.img.ImageToPdfExtensions} needs it, so a consumer gets it only
 * by asking for it (#54)
 */
class ITextIsOptionalForAConsumerTest
{

	/**
	 * The published POM names iText, but as an optional dependency, and it still names the others
	 * as dependencies of every consumer
	 *
	 * @throws Exception
	 *             is thrown if the POM can not be read
	 */
	@Test
	@DisplayName("the published POM names iText as the one optional dependency")
	void thePublishedPomNamesITextAsTheOneOptionalDependency() throws Exception
	{
		NodeList dependencies = DocumentBuilderFactory.newInstance().newDocumentBuilder()
			.parse(new File(System.getProperty("published.pom")))
			.getElementsByTagName("dependency");
		List<String> optional = new ArrayList<>();
		List<String> forEveryone = new ArrayList<>();
		for (int i = 0; i < dependencies.getLength(); i++)
		{
			Element dependency = (Element)dependencies.item(i);
			("true".equals(text(dependency, "optional")) ? optional : forEveryone)
				.add(text(dependency, "groupId") + ":" + text(dependency, "artifactId"));
		}

		assertEquals(List.of("com.itextpdf:itextpdf"), optional);
		assertTrue(forEveryone.contains("com.miglayout:miglayout-swing"), forEveryone.toString());
	}

	private static String text(final Element dependency, final String name)
	{
		NodeList elements = dependency.getElementsByTagName(name);
		return elements.getLength() == 0 ? "" : elements.item(0).getTextContent();
	}
}
