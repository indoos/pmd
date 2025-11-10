package net.sourceforge.pmd.lang.cobol.cpd;

import net.sourceforge.pmd.lang.test.cpd.CpdTextComparisonTest;

public class CobolTokenizerTest extends CpdTextComparisonTest {

    public CobolTokenizerTest() {
        super("cobol", ".cbl");
    }

    @Override
    protected String getResourcePrefix() {
        return "testdata";
    }

    @org.junit.jupiter.api.Test
    void testSample() {
        doTest("cobcalc");
    }
}
