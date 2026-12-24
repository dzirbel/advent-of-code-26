package com.dominiczirbel

/** JUnit category for expensive cases that should run under check but can be skipped by quickTest. */
interface SlowTest

/** Correct expectations that currently fail. Run these separately with the knownIssues task. */
interface KnownIssue
