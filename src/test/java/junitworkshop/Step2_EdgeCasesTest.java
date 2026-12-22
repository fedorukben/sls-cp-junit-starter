// ============================================================
// Ontario Tech University | Student Learning Support (SLS)
// Teaching and Learning Centre · Coding and Programming
// ------------------------------------------------------------
// File:        Step2_EdgeCasesTest.java
// Topic:       Testing with JUnit
// Course:      CSCI 2020U
// Description: Choosing test cases for letterGrade(): typical values,
//              boundaries, and the values just below them. The
//              exactly-80 test catches the bug in the starter code.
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

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

// Run just this step with:
//
//     mvn test -Dtest=Step2_EdgeCasesTest
//
// The hard part of testing isn't JUnit. It's deciding WHICH inputs
// to try. One passing test proves almost nothing: the code might only
// work for that one value.
//
// letterGrade() uses this scale:
//
//   80 and up: A     70 to under 80: B     60 to under 70: C
//   50 to under 60: D     under 50: F
//
// Where would YOU most likely make a mistake writing this? Not at 85
// or 42. At the edges between letters: is exactly 80 an A or a B?
// Bugs cluster at boundaries, so that's where tests go:
//
//   1. A typical value in the middle of a range
//   2. The boundary value itself (exactly 80)
//   3. The value just below it (79.9)
//   4. The very top and bottom of the whole scale (100 and 0)

class Step2_EdgeCasesTest {

    // 1. Typical values: easy, and they should obviously work.
    @Test
    void eightyFiveIsAnA() {
        // TODO 1: Assert that letterGrade(85) is "A". (Strings need no tolerance.)
        fail("TODO: write this test");
    }

    @Test
    void fortyTwoIsAnF() {
        // TODO 1: Assert that letterGrade(42) is "F".
        fail("TODO: write this test");
    }

    // 2. THE BUG HUNT. In the starter code, this test FAILS:
    //
    //     expected: <A> but was: <B>
    //
    // A student with exactly 80% is being given a B. Open
    // GradeCalculator.letterGrade and compare the A line with the
    // lines below it. One character is different. Fix it, then run
    // the whole class again: every test should pass, including the
    // ones that were already passing. (That second part is why you
    // keep old tests around.)
    //
    // Notice that the two typical-value tests above passed even with
    // the bug. Only a boundary test could find it.
    @Test
    void exactlyEightyIsAnA() {
        // TODO 1: Assert that letterGrade(80) is "A", then run it and read the failure.
        fail("TODO: write this test");
    }

    // 3. Just below the boundary.
    @Test
    void justUnderEightyIsAB() {
        // TODO 1: Assert that letterGrade(79.9) is "B".
        fail("TODO: write this test");
    }

    // The same pair at the pass/fail line, where a mistake hurts most.
    @Test
    void exactlyFiftyIsAD() {
        // TODO 1: Assert that letterGrade(50) is "D".
        fail("TODO: write this test");
    }

    @Test
    void justUnderFiftyIsAnF() {
        // TODO 1: Assert that letterGrade(49.9) is "F".
        fail("TODO: write this test");
    }

    // 4. The ends of the whole scale.
    @Test
    void oneHundredIsAnA() {
        // TODO 1: Assert that letterGrade(100) is "A".
        fail("TODO: write this test");
    }

    @Test
    void zeroIsAnF() {
        // TODO 1: Assert that letterGrade(0) is "F".
        fail("TODO: write this test");
    }

    // Notice the repetition: "new GradeCalculator()" in every test,
    // and eight tests that differ only in two values. Step 3 fixes
    // both.
}
