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
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfReader;

/**
 * The test class for the two methods of the class {@link ImageToPdfExtensions}
 */
class ImagesBecomeAPdfTest
{

	/**
	 * Every image gets a page of its own, in the order of the list
	 *
	 * @throws Exception
	 *             is thrown if the pdf can not be written or read
	 */
	@Test
	@DisplayName("every image is a page of its own, as large as the image")
	void everyImageIsAPageAsLargeAsTheImage() throws Exception
	{
		ByteArrayOutputStream pdf = new ByteArrayOutputStream();

		ImageToPdfExtensions.createPdf(pdf, List.of(image(40, 30), image(20, 50)));

		PdfReader reader = new PdfReader(pdf.toByteArray());
		try
		{
			assertEquals(2, reader.getNumberOfPages());
			assertEquals(40, reader.getPageSize(1).getWidth());
			assertEquals(30, reader.getPageSize(1).getHeight());
			assertEquals(20, reader.getPageSize(2).getWidth());
			assertEquals(50, reader.getPageSize(2).getHeight());
		}
		finally
		{
			reader.close();
		}
	}

	/**
	 * Without an image there is no page, and a pdf has at least one
	 */
	@Test
	@DisplayName("a list without an image is refused, and nothing is written")
	void aListWithoutAnImageIsRefused()
	{
		ByteArrayOutputStream pdf = new ByteArrayOutputStream();

		IllegalArgumentException refusal = assertThrows(IllegalArgumentException.class,
			() -> ImageToPdfExtensions.createPdf(pdf, List.of()));

		assertEquals("a pdf needs at least one image, the list is empty", refusal.getMessage());
		assertEquals(0, pdf.size());
	}

	/**
	 * The names of the headers fill the first row of the table
	 */
	@Test
	@DisplayName("the headers are the first row of the table")
	void theHeadersAreTheFirstRow()
	{
		PdfPTable table = ImageToPdfExtensions.newPdfPTable(2, List.of("name", "size"));

		assertEquals(2, table.getNumberOfColumns());
		assertEquals(1, table.getRows().size());
		assertEquals("name", table.getRow(0).getCells()[0].getPhrase().getContent());
		assertEquals("size", table.getRow(0).getCells()[1].getPhrase().getContent());
	}

	private static BufferedImage image(final int width, final int height)
	{
		return new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
	}
}
