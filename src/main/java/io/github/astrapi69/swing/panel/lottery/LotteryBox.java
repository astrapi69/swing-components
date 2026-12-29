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
package io.github.astrapi69.swing.panel.lottery;

import java.util.LinkedHashSet;
import java.util.Objects;

/**
 * The class {@link LotteryBox} represents exactly one lottery box in a lottery ticket
 * <p>
 * Written out from what Lombok generated, so that every member carries its Javadoc
 */
public class LotteryBox
{

	/** The columns for the layout. */
	private int columns = 7;

	/** The index of this box in the lottery ticket. */
	private int index;

	/** The maximum number of selected numbers. */
	private int maxNumbers = 6;

	/** The highest number of this box. */
	private int maxVolume = 49;

	/** The lowest number of this box. */
	private int minVolume = 1;

	/** The rows for the layout. */
	private int rows = 7;

	/** The selected numbers. */
	private LinkedHashSet<Integer> selectedNumbers;

	/** The step from one number to the next. */
	private int step = 1;

	/**
	 * Instantiates a new {@link LotteryBox} with the numbers from 1 to 49 in seven rows and seven
	 * columns, of which six may be selected, and without selected numbers
	 */
	public LotteryBox()
	{
	}

	/**
	 * Instantiates a new {@link LotteryBox} with the given values
	 *
	 * @param columns
	 *            the columns for the layout
	 * @param index
	 *            the index of this box in the lottery ticket
	 * @param maxNumbers
	 *            the maximum number of selected numbers
	 * @param maxVolume
	 *            the highest number of this box
	 * @param minVolume
	 *            the lowest number of this box
	 * @param rows
	 *            the rows for the layout
	 * @param selectedNumbers
	 *            the selected numbers
	 * @param step
	 *            the step from one number to the next
	 */
	public LotteryBox(final int columns, final int index, final int maxNumbers, final int maxVolume,
		final int minVolume, final int rows, final LinkedHashSet<Integer> selectedNumbers,
		final int step)
	{
		this.columns = columns;
		this.index = index;
		this.maxNumbers = maxNumbers;
		this.maxVolume = maxVolume;
		this.minVolume = minVolume;
		this.rows = rows;
		this.selectedNumbers = selectedNumbers;
		this.step = step;
	}

	/**
	 * Creates a new builder that starts with the values of {@link #LotteryBox()}
	 *
	 * @return the new builder
	 */
	public static LotteryBox.LotteryBoxBuilder builder()
	{
		return new LotteryBox.LotteryBoxBuilder();
	}

	/**
	 * Creates a new builder that starts with the values of this object
	 *
	 * @return the new builder
	 */
	public LotteryBox.LotteryBoxBuilder toBuilder()
	{
		return new LotteryBox.LotteryBoxBuilder().columns(this.columns).index(this.index)
			.maxNumbers(this.maxNumbers).maxVolume(this.maxVolume).minVolume(this.minVolume)
			.rows(this.rows).selectedNumbers(this.selectedNumbers).step(this.step);
	}

	/**
	 * Gets the columns for the layout
	 *
	 * @return the columns for the layout
	 */
	public int getColumns()
	{
		return this.columns;
	}

	/**
	 * Gets the index of this box in the lottery ticket
	 *
	 * @return the index of this box in the lottery ticket
	 */
	public int getIndex()
	{
		return this.index;
	}

	/**
	 * Gets the maximum number of selected numbers
	 *
	 * @return the maximum number of selected numbers
	 */
	public int getMaxNumbers()
	{
		return this.maxNumbers;
	}

	/**
	 * Gets the highest number of this box
	 *
	 * @return the highest number of this box
	 */
	public int getMaxVolume()
	{
		return this.maxVolume;
	}

	/**
	 * Gets the lowest number of this box
	 *
	 * @return the lowest number of this box
	 */
	public int getMinVolume()
	{
		return this.minVolume;
	}

	/**
	 * Gets the rows for the layout
	 *
	 * @return the rows for the layout
	 */
	public int getRows()
	{
		return this.rows;
	}

	/**
	 * Gets the selected numbers
	 *
	 * @return the selected numbers
	 */
	public LinkedHashSet<Integer> getSelectedNumbers()
	{
		return this.selectedNumbers;
	}

	/**
	 * Gets the step from one number to the next
	 *
	 * @return the step from one number to the next
	 */
	public int getStep()
	{
		return this.step;
	}

	/**
	 * Sets the columns for the layout
	 *
	 * @param columns
	 *            the columns for the layout
	 */
	public void setColumns(final int columns)
	{
		this.columns = columns;
	}

	/**
	 * Sets the index of this box in the lottery ticket
	 *
	 * @param index
	 *            the index of this box in the lottery ticket
	 */
	public void setIndex(final int index)
	{
		this.index = index;
	}

	/**
	 * Sets the maximum number of selected numbers
	 *
	 * @param maxNumbers
	 *            the maximum number of selected numbers
	 */
	public void setMaxNumbers(final int maxNumbers)
	{
		this.maxNumbers = maxNumbers;
	}

	/**
	 * Sets the highest number of this box
	 *
	 * @param maxVolume
	 *            the highest number of this box
	 */
	public void setMaxVolume(final int maxVolume)
	{
		this.maxVolume = maxVolume;
	}

	/**
	 * Sets the lowest number of this box
	 *
	 * @param minVolume
	 *            the lowest number of this box
	 */
	public void setMinVolume(final int minVolume)
	{
		this.minVolume = minVolume;
	}

	/**
	 * Sets the rows for the layout
	 *
	 * @param rows
	 *            the rows for the layout
	 */
	public void setRows(final int rows)
	{
		this.rows = rows;
	}

	/**
	 * Sets the selected numbers
	 *
	 * @param selectedNumbers
	 *            the selected numbers
	 */
	public void setSelectedNumbers(final LinkedHashSet<Integer> selectedNumbers)
	{
		this.selectedNumbers = selectedNumbers;
	}

	/**
	 * Sets the step from one number to the next
	 *
	 * @param step
	 *            the step from one number to the next
	 */
	public void setStep(final int step)
	{
		this.step = step;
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
		if (!(o instanceof LotteryBox))
		{
			return false;
		}
		final LotteryBox other = (LotteryBox)o;
		return other.canEqual(this) && this.getColumns() == other.getColumns()
			&& this.getIndex() == other.getIndex() && this.getMaxNumbers() == other.getMaxNumbers()
			&& this.getMaxVolume() == other.getMaxVolume()
			&& this.getMinVolume() == other.getMinVolume() && this.getRows() == other.getRows()
			&& this.getStep() == other.getStep()
			&& Objects.equals(this.getSelectedNumbers(), other.getSelectedNumbers());
	}

	/**
	 * Tells whether the given object may be equal to this one: a subclass that adds state overrides
	 * it, so that {@link #equals(Object)} stays symmetric
	 *
	 * @param other
	 *            the object to compare with
	 * @return true if the given object is a {@link LotteryBox}
	 */
	protected boolean canEqual(final Object other)
	{
		return other instanceof LotteryBox;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public int hashCode()
	{
		final int prime = 59;
		int hash = 1;
		hash = hash * prime + this.getColumns();
		hash = hash * prime + this.getIndex();
		hash = hash * prime + this.getMaxNumbers();
		hash = hash * prime + this.getMaxVolume();
		hash = hash * prime + this.getMinVolume();
		hash = hash * prime + this.getRows();
		hash = hash * prime + this.getStep();
		hash = hash * prime
			+ (this.getSelectedNumbers() == null ? 43 : this.getSelectedNumbers().hashCode());
		return hash;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString()
	{
		return "LotteryBox(columns=" + this.getColumns() + ", index=" + this.getIndex()
			+ ", maxNumbers=" + this.getMaxNumbers() + ", maxVolume=" + this.getMaxVolume()
			+ ", minVolume=" + this.getMinVolume() + ", rows=" + this.getRows()
			+ ", selectedNumbers=" + this.getSelectedNumbers() + ", step=" + this.getStep() + ")";
	}

	/**
	 * The builder of a {@link LotteryBox}
	 */
	public static class LotteryBoxBuilder
	{

		/** The columns for the layout. */
		private int columns = 7;

		/** The index of this box in the lottery ticket. */
		private int index;

		/** The maximum number of selected numbers. */
		private int maxNumbers = 6;

		/** The highest number of this box. */
		private int maxVolume = 49;

		/** The lowest number of this box. */
		private int minVolume = 1;

		/** The rows for the layout. */
		private int rows = 7;

		/** The selected numbers. */
		private LinkedHashSet<Integer> selectedNumbers;

		/** The step from one number to the next. */
		private int step = 1;

		LotteryBoxBuilder()
		{
		}

		/**
		 * Sets the columns for the layout
		 *
		 * @param columns
		 *            the columns for the layout
		 * @return {@code this}
		 */
		public LotteryBox.LotteryBoxBuilder columns(final int columns)
		{
			this.columns = columns;
			return this;
		}

		/**
		 * Sets the index of this box in the lottery ticket
		 *
		 * @param index
		 *            the index of this box in the lottery ticket
		 * @return {@code this}
		 */
		public LotteryBox.LotteryBoxBuilder index(final int index)
		{
			this.index = index;
			return this;
		}

		/**
		 * Sets the maximum number of selected numbers
		 *
		 * @param maxNumbers
		 *            the maximum number of selected numbers
		 * @return {@code this}
		 */
		public LotteryBox.LotteryBoxBuilder maxNumbers(final int maxNumbers)
		{
			this.maxNumbers = maxNumbers;
			return this;
		}

		/**
		 * Sets the highest number of this box
		 *
		 * @param maxVolume
		 *            the highest number of this box
		 * @return {@code this}
		 */
		public LotteryBox.LotteryBoxBuilder maxVolume(final int maxVolume)
		{
			this.maxVolume = maxVolume;
			return this;
		}

		/**
		 * Sets the lowest number of this box
		 *
		 * @param minVolume
		 *            the lowest number of this box
		 * @return {@code this}
		 */
		public LotteryBox.LotteryBoxBuilder minVolume(final int minVolume)
		{
			this.minVolume = minVolume;
			return this;
		}

		/**
		 * Sets the rows for the layout
		 *
		 * @param rows
		 *            the rows for the layout
		 * @return {@code this}
		 */
		public LotteryBox.LotteryBoxBuilder rows(final int rows)
		{
			this.rows = rows;
			return this;
		}

		/**
		 * Sets the selected numbers
		 *
		 * @param selectedNumbers
		 *            the selected numbers
		 * @return {@code this}
		 */
		public LotteryBox.LotteryBoxBuilder selectedNumbers(
			final LinkedHashSet<Integer> selectedNumbers)
		{
			this.selectedNumbers = selectedNumbers;
			return this;
		}

		/**
		 * Sets the step from one number to the next
		 *
		 * @param step
		 *            the step from one number to the next
		 * @return {@code this}
		 */
		public LotteryBox.LotteryBoxBuilder step(final int step)
		{
			this.step = step;
			return this;
		}

		/**
		 * Builds a new {@link LotteryBox} with the values of this builder
		 *
		 * @return the new {@link LotteryBox}
		 */
		public LotteryBox build()
		{
			return new LotteryBox(this.columns, this.index, this.maxNumbers, this.maxVolume,
				this.minVolume, this.rows, this.selectedNumbers, this.step);
		}

		/**
		 * {@inheritDoc}
		 */
		@Override
		public String toString()
		{
			return "LotteryBox.LotteryBoxBuilder(columns=" + this.columns + ", index=" + this.index
				+ ", maxNumbers=" + this.maxNumbers + ", maxVolume=" + this.maxVolume
				+ ", minVolume=" + this.minVolume + ", rows=" + this.rows + ", selectedNumbers="
				+ this.selectedNumbers + ", step=" + this.step + ")";
		}
	}
}
