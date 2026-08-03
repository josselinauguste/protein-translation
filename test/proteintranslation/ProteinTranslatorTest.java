package proteintranslation;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProteinTranslatorTest {
    @Test
    void should_translate_rna() {
        ProteinTranslator proteinTranslator = new ProteinTranslator();
        var rna = "AUGUUUUCU";

        var aminoAcids = proteinTranslator.translate(rna);

        assertEquals(List.of("Methionine", "Phenylalanine", "Serine"), aminoAcids);
    }
}