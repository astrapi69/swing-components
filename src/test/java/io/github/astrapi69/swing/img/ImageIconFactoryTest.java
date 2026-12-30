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
package io.github.astrapi69.swing.img;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.InputStream;

import javax.swing.ImageIcon;

import org.apache.batik.transcoder.TranscoderException;
import org.junit.jupiter.api.Test;
import org.meanbean.test.BeanTester;

import io.github.astrapi69.icon.ImageIconFactory;
import io.github.astrapi69.lang.ClassExtensions;

/**
 * The unit test class for the classes {@link ImageIconFactory} and {@link BatikImageIconFactory}
 *
 * @author Asterios Raptis
 */
class ImageIconFactoryTest
{

	/** A picture of 40 to 20, the left half red and the right half blue */
	private static final String SVG_IMAGE = "img/red-and-blue.svg";

	private static void assertHalfRedHalfBlue(final ImageIcon icon, final int width,
		final int height)
	{
		assertEquals(width, icon.getIconWidth());
		assertEquals(height, icon.getIconHeight());
		BufferedImage image = (BufferedImage)icon.getImage();
		assertEquals(Color.RED, new Color(image.getRGB(width / 4, height / 2), true));
		assertEquals(Color.BLUE, new Color(image.getRGB(width * 3 / 4, height / 2), true));
	}

	/**
	 * Test for method
	 * {@link BatikImageIconFactory#newImageIconFromSVG(String, float, float, String)}
	 *
	 * @throws TranscoderException
	 *             is thrown when a transcoder is not able to transcode its input
	 */
	@Test
	public void testNewImageIconFromSVG() throws TranscoderException
	{
		ImageIcon actual = BatikImageIconFactory.newImageIconFromSVG(SVG_IMAGE, 80f, 40f,
			"A description");

		assertHalfRedHalfBlue(actual, 80, 40);
		assertEquals("A description", actual.getDescription());
	}

	/**
	 * Test for method
	 * {@link BatikImageIconFactory#newImageIconFromSVG(InputStream, float, float, String)}
	 *
	 * @throws Exception
	 *             is thrown when the image can not be read or transcoded
	 */
	@Test
	public void testNewImageIconFromSVGWithInputStream() throws Exception
	{
		try (InputStream svgImageAsStream = ClassExtensions.getResourceAsStream(SVG_IMAGE))
		{
			assertNotNull(svgImageAsStream);

			ImageIcon actual = BatikImageIconFactory.newImageIconFromSVG(svgImageAsStream, 20f, 10f,
				"A description");

			assertHalfRedHalfBlue(actual, 20, 10);
			assertEquals("A description", actual.getDescription());
		}
	}

	/**
	 * Test for method {@link BatikImageIconFactory#newImageIconFromSVG(String, float, float)}
	 *
	 * @throws TranscoderException
	 *             is thrown when a transcoder is not able to transcode its input
	 */
	@Test
	public void testNewImageIconFromSVGWithRelativePathWidthAndHeight() throws TranscoderException
	{
		ImageIcon actual = BatikImageIconFactory.newImageIconFromSVG(SVG_IMAGE, 40f, 20f);

		assertHalfRedHalfBlue(actual, 40, 20);
		assertNull(actual.getDescription());
	}

	/**
	 * Test method for {@link ImageIconFactory} with {@link BeanTester}
	 */
	@Test
	public void testWithBeanTester()
	{
		final BeanTester beanTester = new BeanTester();
		beanTester.testBean(ImageIconFactory.class);
	}

}
