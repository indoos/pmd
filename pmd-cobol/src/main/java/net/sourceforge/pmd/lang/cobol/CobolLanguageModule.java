package net.sourceforge.pmd.lang.cobol;

import net.sourceforge.pmd.cpd.Tokenizer;
import net.sourceforge.pmd.lang.LanguagePropertyBundle;
import net.sourceforge.pmd.lang.LanguageMetadata;
import net.sourceforge.pmd.lang.impl.CpdOnlyLanguageModuleBase;
import net.sourceforge.pmd.lang.cobol.cpd.CobolCpdLexer;

public class CobolLanguageModule extends CpdOnlyLanguageModuleBase {

    public CobolLanguageModule() {
        super(LanguageMetadata.withId("cobol").name("Cobol").extensions("cbl", "cob"));
    }

    @Override
    public Tokenizer createCpdLexer(LanguagePropertyBundle bundle) {
        return new CobolCpdLexer();
    }
}
