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
package io.github.astrapi69.layout;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;

/**
 * The unit test class for the class DrawMessage.
 *
 * @version 1.0
 * @author Asterios Raptis
 */
public class DrawMessageTest
{

	private static final int WIDTH = 400;

	private static final int HEIGHT = 40;

	private static long pixelsOf(final BufferedImage image, final Color color)
	{
		return IntStream.of(image.getRGB(0, 0, WIDTH, HEIGHT, null, 0, WIDTH))
			.filter(pixel -> pixel == color.getRGB()).count();
	}

	private static BufferedImage paintedImageOf(final DrawMessage message)
	{
		BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_ARGB);
		message.setSize(WIDTH, HEIGHT);
		Graphics2D graphics = image.createGraphics();
		message.paint(graphics);
		graphics.dispose();
		return image;
	}

	/**
	 * Test method for {@link DrawMessage#paint(java.awt.Graphics)}
	 */
	@Test
	public void testPaintGraphics()
	{
		Color color = new Color(0, 180, 0);

		BufferedImage image = paintedImageOf(
			new DrawMessage("Drawed Message with DrawMessage", color));

		assertTrue(pixelsOf(image, color) > 0);
		assertEquals(0, pixelsOf(image, Color.BLACK));
	}

	/**
	 * Test method for {@link DrawMessage#paint(java.awt.Graphics)} with a blank message
	 */
	@Test
	public void testPaintGraphicsWithBlankMessage()
	{
		Color color = new Color(0, 180, 0);

		BufferedImage image = paintedImageOf(new DrawMessage(" ", color));

		assertEquals(0, pixelsOf(image, color));
	}

}
