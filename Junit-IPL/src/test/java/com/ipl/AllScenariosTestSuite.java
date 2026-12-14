package com.ipl;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("All com.ipl.Scenarios Test Suite")
@SelectClasses({
        MatchesPerYearTest.class,
        WinsPerTeamTest.class,
        ExtraRunsPerSeasonTest.class,
        TopEconomicalBowlersTest.class,
        PlayerTookMostCatchesByTeamTest.class
})
public class AllScenariosTestSuite {
    // This class remains empty. It is just a container for the @Suite annotations.
}
