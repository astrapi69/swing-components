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
package io.github.astrapi69.swing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

/**
 * What a user does in a component of this library is the business of the application that shows it:
 * the library writes nothing to the console
 */
class NothingIsPrintedTest
{

	private static final Path SOURCES = Path.of("src/main/java");

	private static final Pattern PRINTS = Pattern
		.compile("\\bSystem\\.(out|err)\\b|\\bprintStackTrace\\(\\)");

	@Test
	void noClassOfTheLibraryWritesToTheConsole() throws IOException
	{
		List<Path> sources;
		try (Stream<Path> files = Files.walk(SOURCES))
		{
			sources = files.filter(file -> file.toString().endsWith(".java")).toList();
		}

		assertFalse(sources.isEmpty(), "no source file found in " + SOURCES.toAbsolutePath());
		assertEquals(List.of(),
			sources.stream().flatMap(NothingIsPrintedTest::printingLinesOf).toList());
	}

	private static Stream<String> printingLinesOf(final Path source)
	{
		List<String> lines;
		try
		{
			lines = Files.readAllLines(source);
		}
		catch (IOException unreadable)
		{
			throw new UncheckedIOException(unreadable);
		}
		return IntStream.range(0, lines.size()).filter(i -> PRINTS.matcher(lines.get(i)).find())
			.mapToObj(i -> SOURCES.relativize(source) + ":" + (i + 1));
	}
}
