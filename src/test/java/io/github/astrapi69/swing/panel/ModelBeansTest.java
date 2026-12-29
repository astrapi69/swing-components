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
package io.github.astrapi69.swing.panel;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import io.github.astrapi69.swing.panel.login.pw.ChangePasswordModelBean;
import io.github.astrapi69.swing.panel.login.pw.PasswordBean;
import io.github.astrapi69.swing.panel.lottery.LotteryBox;
import io.github.astrapi69.swing.panel.network.NetworkSettingsModelBean;

/**
 * The model classes are written out from what Lombok generated: these tests pin what the generated
 * members did
 */
class ModelBeansTest
{

	/**
	 * One property of a model class
	 *
	 * @param <T>
	 *            the generic type of the model class
	 * @param name
	 *            the name of the property
	 * @param setter
	 *            the setter
	 * @param getter
	 *            the getter
	 * @param given
	 *            a value that is not the default
	 */
	record Property<T> (String name, BiConsumer<T, Object> setter, Function<T, Object> getter,
		Object given) {
	}

	/**
	 * A model class
	 *
	 * @param <T>
	 *            the generic type of the model class
	 * @param empty
	 *            creates an object with the default values
	 * @param built
	 *            builds an object with a builder that was given nothing
	 * @param copy
	 *            builds a copy with the builder of an object
	 * @param text
	 *            the text of an object with the default values
	 * @param properties
	 *            the properties
	 */
	record Bean<T> (Supplier<T> empty, Supplier<T> built, Function<T, T> copy, String text,
		List<Property<T>> properties) {
		@Override
		public String toString()
		{
			return empty.get().getClass().getSimpleName();
		}
	}

	static Stream<Bean<?>> beans()
	{
		return Stream.of(
			new Bean<>(LotteryBox::new, () -> LotteryBox.builder().build(),
				box -> box.toBuilder().build(),
				"LotteryBox(columns=7, index=0, maxNumbers=6, maxVolume=49, minVolume=1, rows=7, "
					+ "selectedNumbers=null, step=1)",
				List.of(
					new Property<>("columns", (box, value) -> box.setColumns((int)value),
						LotteryBox::getColumns, 8),
					new Property<>("index", (box, value) -> box.setIndex((int)value),
						LotteryBox::getIndex, 2),
					new Property<>("maxNumbers", (box, value) -> box.setMaxNumbers((int)value),
						LotteryBox::getMaxNumbers, 5),
					new Property<>("maxVolume", (box, value) -> box.setMaxVolume((int)value),
						LotteryBox::getMaxVolume, 50),
					new Property<>("minVolume", (box, value) -> box.setMinVolume((int)value),
						LotteryBox::getMinVolume, 3),
					new Property<>("rows", (box, value) -> box.setRows((int)value),
						LotteryBox::getRows, 10),
					new Property<>("selectedNumbers",
						(box, value) -> box.setSelectedNumbers((LinkedHashSet<Integer>)value),
						LotteryBox::getSelectedNumbers, new LinkedHashSet<>(List.of(4, 11))),
					new Property<>("step", (box, value) -> box.setStep((int)value),
						LotteryBox::getStep, 9))),
			new Bean<>(NetworkSettingsModelBean::new,
				() -> NetworkSettingsModelBean.builder().build(),
				settings -> settings.toBuilder().build(),
				"NetworkSettingsModelBean(host=null, password=null, port=null, proxy=null, "
					+ "proxyAuthetication=null, rememberPassword=null, socks=null, username=null)",
				List.of(
					new Property<>("host", (settings, value) -> settings.setHost((String)value),
						NetworkSettingsModelBean::getHost, "example.org"),
					new Property<>("password",
						(settings, value) -> settings.setPassword((String)value),
						NetworkSettingsModelBean::getPassword, "p"),
					new Property<>("port", (settings, value) -> settings.setPort((Integer)value),
						NetworkSettingsModelBean::getPort, 8080),
					new Property<>("proxy", (settings, value) -> settings.setProxy((Boolean)value),
						NetworkSettingsModelBean::getProxy, true),
					new Property<>("proxyAuthetication",
						(settings, value) -> settings.setProxyAuthetication((Boolean)value),
						NetworkSettingsModelBean::getProxyAuthetication, true),
					new Property<>("rememberPassword",
						(settings, value) -> settings.setRememberPassword((Boolean)value),
						NetworkSettingsModelBean::getRememberPassword, true),
					new Property<>("socks", (settings, value) -> settings.setSocks((Boolean)value),
						NetworkSettingsModelBean::getSocks, true),
					new Property<>("username",
						(settings, value) -> settings.setUsername((String)value),
						NetworkSettingsModelBean::getUsername, "u"))),
			new Bean<>(ChangePasswordModelBean::new,
				() -> ChangePasswordModelBean.builder().build(), bean -> bean.toBuilder().build(),
				"ChangePasswordModelBean(currentPassword=, newPassword=, repeatNewPassword=, "
					+ "username=)",
				List.of(
					new Property<>("currentPassword",
						(bean, value) -> bean.setCurrentPassword((String)value),
						ChangePasswordModelBean::getCurrentPassword, "a"),
					new Property<>("newPassword",
						(bean, value) -> bean.setNewPassword((String)value),
						ChangePasswordModelBean::getNewPassword, "b"),
					new Property<>("repeatNewPassword",
						(bean, value) -> bean.setRepeatNewPassword((String)value),
						ChangePasswordModelBean::getRepeatNewPassword, "c"),
					new Property<>("username", (bean, value) -> bean.setUsername((String)value),
						ChangePasswordModelBean::getUsername, "d"))),
			new Bean<>(PasswordBean::new, () -> PasswordBean.builder().build(),
				bean -> bean.toBuilder().build(),
				"PasswordBean(password=null, repeatPassword=null)",
				List.of(
					new Property<>("password", (bean, value) -> bean.setPassword((String)value),
						PasswordBean::getPassword, "a"),
					new Property<>("repeatPassword",
						(bean, value) -> bean.setRepeatPassword((String)value),
						PasswordBean::getRepeatPassword, "b"))));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("beans")
	<T> void aNewObjectAndABuiltOneHaveTheSameDefaults(Bean<T> bean)
	{
		assertAll(() -> assertEquals(bean.text(), bean.empty().get().toString()),
			() -> assertEquals(bean.empty().get(), bean.built().get()),
			() -> assertEquals(bean.empty().get().hashCode(), bean.built().get().hashCode()));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("beans")
	<T> void everyPropertyCountsForTheEqualityTheTextAndTheCopy(Bean<T> bean)
	{
		for (Property<T> property : bean.properties())
		{
			T changed = bean.empty().get();
			property.setter().accept(changed, property.given());
			T copy = bean.copy().apply(changed);
			assertAll(property.name(),
				() -> assertEquals(property.given(), property.getter().apply(changed)),
				() -> assertEquals(property.given(), property.getter().apply(copy)),
				() -> assertNotEquals(bean.empty().get(), changed),
				() -> assertNotEquals(changed, bean.empty().get()),
				() -> assertNotEquals(bean.empty().get().hashCode(), changed.hashCode()),
				() -> assertEquals(changed, copy),
				() -> assertEquals(changed.hashCode(), copy.hashCode()),
				() -> assertTrue(
					changed.toString().contains(property.name() + "=" + property.given()),
					changed.toString()));
		}
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("beans")
	<T> void anObjectIsEqualToItselfAndToNoOtherType(Bean<T> bean)
	{
		T object = bean.empty().get();
		assertAll(() -> assertEquals(object, object), () -> assertFalse(object.equals(null)),
			() -> assertFalse(object.equals("text")));
	}

	@ParameterizedTest(name = "{0}")
	@MethodSource("beans")
	<T> void theTextOfTheBuilderNamesEveryProperty(Bean<T> bean)
		throws NoSuchMethodException, IllegalAccessException, InvocationTargetException
	{
		Method toBuilder = bean.empty().get().getClass().getMethod("toBuilder");
		String text = toBuilder.invoke(bean.empty().get()).toString();
		for (Property<T> property : bean.properties())
		{
			assertTrue(text.contains(property.name() + "="), text);
		}
	}

	@Test
	void aSubclassThatRefusesIsNotEqualToItsSuperclass()
	{
		PasswordBean refusing = new PasswordBean()
		{
			@Override
			protected boolean canEqual(Object other)
			{
				return false;
			}
		};
		assertNotEquals(new PasswordBean(), refusing);
	}
}
