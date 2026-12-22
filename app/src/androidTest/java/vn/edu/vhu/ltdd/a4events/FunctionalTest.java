package vn.edu.vhu.ltdd.a4events;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Test;
import org.junit.runner.RunWith;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;
import static org.hamcrest.Matchers.containsString;

@RunWith(AndroidJUnit4.class)
public class FunctionalTest {
    @Test public void calculatorAndRestore() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            onView(withId(R.id.edtSoA)).perform(replaceText("10"), closeSoftKeyboard());
            onView(withId(R.id.edtSoB)).perform(replaceText("2"), closeSoftKeyboard());
            int[] buttons = {R.id.btnCong, R.id.btnTru, R.id.btnNhan, R.id.btnChia};
            String[] results = {"12.00", "8.00", "20.00", "5.00"};
            for (int i = 0; i < buttons.length; i++) {
                onView(withId(buttons[i])).perform(scrollTo(), click());
                onView(withId(R.id.tvKetQua)).check(matches(withText(containsString(results[i]))));
            }
            scenario.recreate();
            onView(withId(R.id.tvKetQua)).check(matches(withText(containsString("5.00"))));
            onView(withId(R.id.tvLichSu)).check(matches(withText(containsString("12.00"))));
            onView(withId(R.id.edtSoB)).perform(scrollTo(), replaceText("0"), closeSoftKeyboard());
            onView(withId(R.id.btnChia)).perform(scrollTo(), click());
            onView(withId(R.id.edtSoB)).check(matches(hasErrorText("Không thể chia cho 0")));
        }
    }

    @Test public void bmiMetersAndCentimeters() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            onView(withId(R.id.edtCanNang)).perform(scrollTo(), replaceText("60"), closeSoftKeyboard());
            for (String height : new String[]{"170", "1.70"}) {
                onView(withId(R.id.edtChieuCao)).perform(scrollTo(), replaceText(height), closeSoftKeyboard());
                onView(withId(R.id.btnTinhBmi)).perform(scrollTo(), click());
                onView(withId(R.id.tvBmi)).check(matches(withText("BMI = 20.8")));
                onView(withId(R.id.tvPhanLoai)).check(matches(withText("Bình thường")));
            }
            scenario.recreate();
            onView(withId(R.id.tvBmi)).check(matches(withText("BMI = 20.8")));
            onView(withId(R.id.tvPhanLoai)).check(matches(withText("Bình thường")));
            onView(withId(R.id.edtCanNang)).perform(scrollTo(), replaceText("0"), closeSoftKeyboard());
            onView(withId(R.id.btnTinhBmi)).perform(scrollTo(), click());
            onView(withId(R.id.tvBmi)).check(matches(withText("")));
        }
    }
}
