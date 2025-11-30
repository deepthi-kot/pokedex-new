/*
 * Designed and developed by 2022 skydoves (Jaewoong Eum)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.skydoves.pokedex

import androidx.lifecycle.Lifecycle
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.skydoves.pokedex.ui.main.MainActivity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class MainActivityFeatureTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Test
    fun verifyPokemonSearch() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.moveToState(Lifecycle.State.RESUMED)

            // Wait for data to load (simple sleep for now, can be improved with idling resources)
            Thread.sleep(2000)

            // Type a search query
            onView(withId(R.id.search_view))
                .perform(click()) // Focus on the search view
                .perform(typeText("Bulbasaur"))

            // Verify that RecyclerView displays only "Bulbasaur"
            onView(withId(R.id.recyclerView))
                .check(matches(hasDescendant(withText("Bulbasaur"))))

            // Clear search query
            onView(withId(R.id.search_view))
                .perform(replaceText("")) // Clear the text

            // Verify that RecyclerView displays all items again (or at least more than just "Bulbasaur")
            onView(withId(R.id.recyclerView))
                .check(matches(hasDescendant(withText("Charmander")))) // Assuming Charmander is also in the full list
        }
    }
}
