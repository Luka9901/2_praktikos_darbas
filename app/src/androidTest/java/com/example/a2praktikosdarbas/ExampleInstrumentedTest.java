package com.example.a2praktikosdarbas;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.MediumTest;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;

@RunWith(AndroidJUnit4.class)
@MediumTest
public class ExampleInstrumentedTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testCountChars() {
        final String givenString = "Hello world";
        final String expectedResult = "11";

        // Įvedamas tekstas
        onView(withId(R.id.edUserInput)).perform(replaceText(givenString));
        // Pasirenkamas spinner "Chars"
        onView(withId(R.id.spinner)).perform(click());
        onView(withText("Chars")).perform(click());
        // Paspaudžiamas mygtukas
        onView(withId(R.id.btnCount)).perform(click());
        // Patikrinamas rezultatas
        onView(withId(R.id.tvResult)).check(matches(withText(expectedResult)));
    }

    @Test
    public void testCountWords() {
        final String givenString = "Hello world again";
        final String expectedResult = "3";

        onView(withId(R.id.edUserInput)).perform(replaceText(givenString));
        onView(withId(R.id.spinner)).perform(click());
        onView(withText("Words")).perform(click());
        onView(withId(R.id.btnCount)).perform(click());
        onView(withId(R.id.tvResult)).check(matches(withText(expectedResult)));
    }

    @Test
    public void testCountSentences() {
        final String givenString = "Hello world. This is a test. Another sentence.";
        final String expectedResult = "3";

        onView(withId(R.id.edUserInput)).perform(replaceText(givenString));
        onView(withId(R.id.spinner)).perform(click());
        onView(withText("Sentences")).perform(click());
        onView(withId(R.id.btnCount)).perform(click());
        onView(withId(R.id.tvResult)).check(matches(withText(expectedResult)));
    }

    @Test
    public void testCountNumbers() {
        final String givenString = "abc 123 456 def";
        final String expectedResult = "2";

        onView(withId(R.id.edUserInput)).perform(replaceText(givenString));
        onView(withId(R.id.spinner)).perform(click());
        onView(withText("Numbers")).perform(click());
        onView(withId(R.id.btnCount)).perform(click());
        onView(withId(R.id.tvResult)).check(matches(withText(expectedResult)));
    }

    @Test
    public void testEmptyInputLeavesResultEmpty() {
        final String givenString = "";

        onView(withId(R.id.edUserInput)).perform(replaceText(givenString));
        onView(withId(R.id.spinner)).perform(click());
        onView(withText("Chars")).perform(click());
        onView(withId(R.id.btnCount)).perform(click());
        onView(withId(R.id.tvResult)).check(matches(withText("")));
    }
}