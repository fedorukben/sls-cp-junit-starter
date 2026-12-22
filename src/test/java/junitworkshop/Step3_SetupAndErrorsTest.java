// ============================================================
// Ontario Tech University | Student Learning Support (SLS)
// Teaching and Learning Centre · Coding and Programming
// ------------------------------------------------------------
// File:        Step3_SetupAndErrorsTest.java
// Topic:       Testing with JUnit
// Course:      CSCI 2020U
// Description: Tidier tests: @BeforeEach for shared setup,
//              @ParameterizedTest to run one test over a table of
//              data, and assertThrows to check bad input is rejected.
// Author:      Benjamin D. Fedoruk
// Contact:     Benjamin.Fedoruk@ontariotechu.ca
// Created:     2026-12-22
// License:     SPDX-License-Identifier: MIT  (see LICENSE)
//
// This is a learning resource, not an assignment solution.
// Do not submit it, or adapt it and submit it, as your own work.
// ============================================================

package junitworkshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

// Run just this step with:
//
//     mvn test -Dtest=Step3_SetupAndErrorsTest

class Step3_SetupAndErrorsTest {

    // ------------------------------------------------------------
    // Part A: shared setup with @BeforeEach
    // ------------------------------------------------------------

    // The calculator is now a field, and setUp() fills it in.
    private GradeCalculator calc;

    // @BeforeEach runs before EVERY test, not once for the class.
    // So each test gets a brand-new calculator, and no test can leave
    // behind a mess that makes the next one pass or fail by accident.
    // Tests that depend on each other are miserable to debug: one
    // failure drags three others down with it.
    @BeforeEach
    void setUp() {
        // TODO: give calc a brand-new GradeCalculator.
    }

    // ------------------------------------------------------------
    // Part B: one test, many inputs, with @ParameterizedTest
    // ------------------------------------------------------------

    // Step 2 had eight tests that were all the same apart from the
    // percentage and the expected letter. Here they are as ONE test
    // and a table.
    //
    // Each line of @CsvSource is one run of the test: the first value
    // goes into "percent", the second into "expected". JUnit reports
    // each row separately, so you can still see exactly which one
    // failed. Adding a case is now one line, not five.
    //
    // @DisplayName and the name pattern only change how the results
    // are labelled, which makes a failure report easier to read.

    @DisplayName("letterGrade at every boundary")
    @ParameterizedTest(name = "{0}% gives {1}")
    @CsvSource({
        "100,  A",
        "80,   A",
        "79.9, B",
        "70,   B",
        "69.9, C",
        "60,   C",
        "59.9, D",
        "50,   D",
        "49.9, F",
        "0,    F"
    })
    void letterGradeBoundaries(double percent, String expected) {
        // TODO 1: One line: assert that letterGrade(percent) equals expected.
        fail("TODO: write this test");
    }

    // ------------------------------------------------------------
    // Part C: testing that bad input is REJECTED
    // ------------------------------------------------------------

    // Some of the most important tests check that the code refuses
    // nonsense. GradeCalculator promises to throw an
    // IllegalArgumentException for marks that can't be real.
    //
    // assertThrows(ExceptionType.class, () -> code that should throw)
    //
    // The "() -> ..." is a lambda: a little piece of code we hand to
    // JUnit WITHOUT running it. JUnit runs it, catches the exception,
    // and passes the test only if the right type was thrown.
    // (If we called calc.average(...) directly, the exception would
    // crash the test before assertThrows ever saw it.)

    @Test
    void aMarkOverOneHundredIsRejected() {
        // TODO 1: assertThrows(IllegalArgumentException.class, () -> ...)
        // TODO 2: with the marks {90, 101}.
        fail("TODO: write this test");
    }

    // Boundaries again: 101 is just above the top, so -1 is just
    // below the bottom. Test both sides.
    @Test
    void aNegativeMarkIsRejected() {
        // TODO 1: Same idea, with the marks {-1, 80}.
        fail("TODO: write this test");
    }

    // Without the check, an empty array would divide by zero and give
    // NaN ("not a number") instead of an error. A quiet wrong answer is
    // worse than a loud one.
    @Test
    void noMarksAtAllIsRejected() {
        // TODO 1: Same idea, with an empty array: new int[] {}
        fail("TODO: write this test");
    }

    // assertThrows also HANDS BACK the exception, so you can check
    // its message. A helpful error message is part of the behaviour.
    @Test
    void theErrorMessageNamesTheBadMark() {
        // TODO 1: Keep what assertThrows returns, for the marks {88, 150, 72}.
        // TODO 2: Then assertEquals the expected message against e.getMessage().
        fail("TODO: write this test");
    }
}
