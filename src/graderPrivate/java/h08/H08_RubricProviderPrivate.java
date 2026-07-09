package h08;

import h08.interfaces.*;
import h08.implementations.MyStringVariadicFunctionImplementationTests;
import h08.implementations.MyStringBiFunctionImplementationTests;
import h08.implementations.MyStringFunctionImplementationTests;
import h08.nodesSimple.VariadicNodeTests;
import h08.nodesSimple.BinaryNodeTests;
import h08.nodesSimple.ChainNodeTests;
import h08.nodesSimple.UnaryNodeTests;
import org.sourcegrade.jagr.api.rubric.Criterion;
import org.sourcegrade.jagr.api.rubric.JUnitTestRef;
import org.sourcegrade.jagr.api.rubric.Rubric;
import org.sourcegrade.jagr.api.rubric.RubricProvider;

import static org.tudalgo.algoutils.tutor.general.jagr.RubricUtils.criterion;

public class H08_RubricProviderPrivate implements RubricProvider {

    private static final Criterion H1 = Criterion.builder()
        .shortDescription("H8.1 | Nullstellige Operationen (Konstanten)")
        .addChildCriteria(
            criterion("Das Interface MyDoubleSupplier und die Methode get sind korrekt deklariert", 1,
                JUnitTestRef.ofMethod(() -> MyStringSupplierTests.class.getDeclaredMethod("testClassDefinition")),
                JUnitTestRef.ofMethod(() -> MyStringSupplierTests.class.getDeclaredMethod("testMethodDefinition_get")))
        ).build();

    private static final Criterion H2_1 = Criterion.builder()
        .shortDescription("H8.2.1 | Functional Interface für einstellige Operationen")
        .addChildCriteria(
            criterion("Das Interface MyDoubleFunction und die Methode apply sind korrekt deklariert", 1,
                JUnitTestRef.ofMethod(() -> MyStringFunctionTests.class.getDeclaredMethod("testClassDefinition")),
                JUnitTestRef.ofMethod(() -> MyStringFunctionTests.class.getDeclaredMethod("testMethodDefinition_apply")))
        ).build();

    private static final Criterion H2_2 = Criterion.builder()
        .shortDescription("H8.2.2 | MyDoubleFunction Interface implementieren")
        .addChildCriteria(
            criterion("Die Methode sqr ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringFunctionImplementationTests.class.getDeclaredMethod("testMethodImpl", double.class))),
            criterion("Die Quadrat-Implementierung via. Klasse Sqr ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringFunctionImplementationTests.class.getDeclaredMethod("testClassImpl", double.class))),
            criterion("Die Quadrat-Implementierung via. anonyme Klasse ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringFunctionImplementationTests.class.getDeclaredMethod("testAnonymousClassImpl", double.class))),
            criterion("Die Quadrat-Implementierung via. Lambda ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringFunctionImplementationTests.class.getDeclaredMethod("testLambdaImpl", double.class))),
            criterion("Die Wurzel-Implementierung via. Methodenreferenz ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringFunctionImplementationTests.class.getDeclaredMethod("testMethodReferenceImpl", double.class))),
            criterion("Das Lambda ist nicht in Kurzform", -1,
                JUnitTestRef.ofMethod(() -> MyStringFunctionImplementationTests.class.getDeclaredMethod("testVA")))
        ).build();

    private static final Criterion H2 = Criterion.builder()
        .shortDescription("H8.2 | Einstellige Operationen")
        .addChildCriteria(H2_1, H2_2)
        .build();

    private static final Criterion H3_1 = Criterion.builder()
        .shortDescription("H8.3.1 | Functional Interface für zweistellige Operationen")
        .addChildCriteria(
            criterion("Das Interface MyDoubleBiFunction und die Methode apply sind korrekt deklariert", 1,
                JUnitTestRef.ofMethod(() -> MyStringBiFunctionTests.class.getDeclaredMethod("testClassDefinition")),
                JUnitTestRef.ofMethod(() -> MyStringBiFunctionTests.class.getDeclaredMethod("testMethodDefinition_apply")))
        ).build();

    private static final Criterion H3_2 = Criterion.builder()
        .shortDescription("H8.3.2 | MyDoubleBiFunction Interface implementieren")
        .addChildCriteria(
            criterion("Die Methode sub ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringBiFunctionImplementationTests.class.getDeclaredMethod("testMethodImpl", double.class, double.class))),
            criterion("Die Subtraktion-Implementierung in der Klasse Sub ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringBiFunctionImplementationTests.class.getDeclaredMethod("testClassImpl", double.class, double.class))),
            criterion("Die Subtraktion-Implementierung via. anonyme Klasse ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringBiFunctionImplementationTests.class.getDeclaredMethod("testAnonymousClassImpl", double.class, double.class))),
            criterion("Die Subtraktion-Implementierung via. Lambda ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringBiFunctionImplementationTests.class.getDeclaredMethod("testLambdaImpl", double.class, double.class))),
            criterion("Das Lambda ist nicht in Langform", -1,
                JUnitTestRef.ofMethod(() -> MyStringBiFunctionImplementationTests.class.getDeclaredMethod("testVA")))
        ).build();

    private static final Criterion H3 = Criterion.builder()
        .shortDescription("H8.3 | Zweistellige Operationen")
        .addChildCriteria(H3_1, H3_2)
        .build();

    private static final Criterion H4_1 = Criterion.builder()
        .shortDescription("H8.4.1 | Functional Interface für mehrstellige Operationen")
        .addChildCriteria(
            criterion("Das Interface MyDoubleArrayFunction und die Methode apply sind korrekt deklariert", 1,
                JUnitTestRef.ofMethod(() -> MyStringVariadicFunctionTests.class.getDeclaredMethod("testClassDefinition")),
                JUnitTestRef.ofMethod(() -> MyStringVariadicFunctionTests.class.getDeclaredMethod("testMethodDefinition_apply")))
        ).build();

    private static final Criterion H4_2 = Criterion.builder()
        .shortDescription("H8.4.2 | Mehrstelliges Produkt")
        .addChildCriteria(
            criterion("Die Methode prod ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringVariadicFunctionImplementationTests.class.getDeclaredMethod("testMethodImpl", double[].class))),
            criterion("Die Produkt-Implementierung in der Klasse Prod ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringVariadicFunctionImplementationTests.class.getDeclaredMethod("testClassImpl", double[].class))),
            criterion("Die Produkt-Implementierung via. Lambda ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> MyStringVariadicFunctionImplementationTests.class.getDeclaredMethod("testLambdaImpl", double[].class))),
            criterion("Das Lambda ist nicht in Langform", -1,
                JUnitTestRef.ofMethod(() -> MyStringVariadicFunctionImplementationTests.class.getDeclaredMethod("testVA")))
        ).build();

    private static final Criterion H4 = Criterion.builder()
        .shortDescription("H8.4 | Mehrstellige Operationen")
        .addChildCriteria(H4_1, H4_2)
        .build();

    private static final Criterion H5_1 = Criterion.builder()
        .shortDescription("H8.5.1 | Node für einstellige Operationen")
        .addChildCriteria(
            criterion("evaluate gibt das korrekte Ergebnis zurück", 1,
                JUnitTestRef.ofMethod(() -> UnaryNodeTests.class.getDeclaredMethod("testEvaluate", double.class)))
        ).build();

    private static final Criterion H5_2 = Criterion.builder()
        .shortDescription("H8.5.2 | Node für zweistellige Operationen")
        .addChildCriteria(
            criterion("evaluate gibt das korrekte Ergebnis bei einer kommutativen Operation zurück", 1,
                JUnitTestRef.ofMethod(() -> BinaryNodeTests.class.getDeclaredMethod("testEvaluate_commutative", double.class, double.class))),
            criterion("evaluate gibt das korrekte Ergebnis bei einer nicht kommutativen Operation zurück", 1,
                JUnitTestRef.ofMethod(() -> BinaryNodeTests.class.getDeclaredMethod("testEvaluate_nonCommutative", double.class, double.class)))
        ).build();

    private static final Criterion H5_3 = Criterion.builder()
        .shortDescription("H8.5.3 | Node für mehrstellige Operationen")
        .addChildCriteria(
            criterion("evaluate gibt das korrekte Ergebnis bei einer assoziativen Operation zurück", 1,
                JUnitTestRef.ofMethod(() -> VariadicNodeTests.class.getDeclaredMethod("testEvaluate_associative", double[].class))),
            criterion("evaluate gibt das korrekte Ergebnis bei einer nicht assoziativen Operation zurück", 1,
                JUnitTestRef.ofMethod(() -> VariadicNodeTests.class.getDeclaredMethod("testEvaluate_nonAssociative", double[].class)))
        ).build();

    private static final Criterion H5 = Criterion.builder()
        .shortDescription("H8.5 | Ausdrucksbäume konstruieren")
        .addChildCriteria(H5_1, H5_2, H5_3)
        .build();

    private static final Criterion H6_1 = Criterion.builder()
        .shortDescription("H8.6.1 | Seitenlänge: Abstand zwischen zwei Punkten")
        .addChildCriteria(
            criterion("Die zurückgegebene Node berechnet die korrekte Distanz für ax < bx & ay < by", 1,
                JUnitTestRef.ofMethod(() -> PaperFormatterTests.class.getDeclaredMethod("testPointDistance1", double.class, double.class))),
            criterion("Die zurückgegebene Node berechnet die korrekte Distanz für ax > bx & ay > by", 1,
                JUnitTestRef.ofMethod(() -> PaperFormatterTests.class.getDeclaredMethod("testPointDistance2", double.class, double.class)))
        ).build();

    private static final Criterion H6_2 = Criterion.builder()
        .shortDescription("H8.6.2 | Halber Umfang eines Dreiecks")
        .addChildCriteria(
            criterion("Die zurückgegebene Node berechnet korrekte den halben Umfang eines gleichseitigen Dreiecks", 1,
                JUnitTestRef.ofMethod(() -> PaperFormatterTests.class.getDeclaredMethod("testHalfTrianglePerimeter1"))),
            criterion("Die zurückgegebene Node berechnet korrekte den halben Umfang eines stumpfwinkligen Dreiecks", 1,
                JUnitTestRef.ofMethod(() -> PaperFormatterTests.class.getDeclaredMethod("testHalfTrianglePerimeter2")))
        ).build();

    private static final Criterion H6_3 = Criterion.builder()
        .shortDescription("H8.6.3 | Flächenberechnung mit dem Satz des Heron")
        .addChildCriteria(
            criterion("Die zurückgegebene Node berechnet den korrekten Flächeninhalt 0 beim Dreieck AAA", 1,
                JUnitTestRef.ofMethod(() -> PaperFormatterTests.class.getDeclaredMethod("testHeron_same"))),
            criterion("Die zurückgegebene Node berechnet den korrekten Flächeninhalt 0 bei einem Dreieck mit 180° Winkel (\"degeneriertes Dreieck\")", 1,
                JUnitTestRef.ofMethod(() -> PaperFormatterTests.class.getDeclaredMethod("testHeron_flat"))),
            criterion("Die zurückgegebene Node berechnet den korrekten Flächeninhalt bei einem Dreieck mit Hypotenuse c", 1,
                JUnitTestRef.ofMethod(() -> PaperFormatterTests.class.getDeclaredMethod("testHeron_hypoC"))),
            criterion("Die zurückgegebene Node berechnet den korrekten Flächeninhalt bei einem Dreieck mit Hypotenuse a", 1,
                JUnitTestRef.ofMethod(() -> PaperFormatterTests.class.getDeclaredMethod("testHeron_hypoA")))
        ).build();

    private static final Criterion H6 = Criterion.builder()
        .shortDescription("H8.6 | Satz des Heron")
        .addChildCriteria(H6_1, H6_2, H6_3)
        .build();

    private static final Criterion H7_1 = Criterion.builder()
        .shortDescription("H8.7.1 | Klasse ChainNode")
        .addChildCriteria(
            criterion("evaluate berechnet das korrekte Ergebnis, wenn es nur eine Operation gibt", 1,
                JUnitTestRef.ofMethod(() -> ChainNodeTests.class.getDeclaredMethod("testEvaluate_oneOp", double.class))),
            criterion("evaluate berechnet das korrekte Ergebnis, wenn es mehrere nicht kommutative Operationen gibt", 1,
                JUnitTestRef.ofMethod(() -> ChainNodeTests.class.getDeclaredMethod("testEvaluate_nonCommutativeOps", double.class)))
        ).build();

    private static final Criterion H7_2 = Criterion.builder()
        .shortDescription("H8.7.2 | ChainNode verwenden")
        .addChildCriteria(
            criterion("Die zurückgegebene Node berechnet das korrekte Ergebnis", 1,
                JUnitTestRef.ofMethod(() -> MyChainedFunctionTests.class.getDeclaredMethod("testAdd2Sqrt", double.class))),
            criterion("Die zurückgegebene Node ist keine ChainNode", -1,
                JUnitTestRef.ofMethod(() -> MyChainedFunctionTests.class.getDeclaredMethod("testVA")))
        ).build();

    private static final Criterion H7 = Criterion.builder()
        .shortDescription("H8.7 | Unary Chain")
        .addChildCriteria(H7_1, H7_2)
        .build();

    private static final Rubric RUBRIC = Rubric.builder()
        .title("H08 | Arithmetische Ausdrücke")
        .addChildCriteria(H1, H2, H3, H4, H5, H6, H7)
        .build();

    @Override
    public Rubric getRubric() {
        return RUBRIC;
    }
}
