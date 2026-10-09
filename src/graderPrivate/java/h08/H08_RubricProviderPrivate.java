package h08;

import org.sourcegrade.jagr.api.rubric.Criterion;
import org.sourcegrade.jagr.api.rubric.JUnitTestRef;
import org.sourcegrade.jagr.api.rubric.Rubric;
import org.sourcegrade.jagr.api.rubric.RubricProvider;

import static org.tudalgo.algoutils.tutor.general.jagr.RubricUtils.criterion;

@SuppressWarnings({"unused"})
public class H08_RubricProviderPrivate implements RubricProvider {
    private static final Criterion H1_1 = Criterion.builder()
        .shortDescription("H1.1 | Functional Interface: Virtuelle Teilchen werden real")
        .minPoints(0)
        .addChildCriteria(
            criterion("Das Interface MyStringSupplier und die Methode get sind korrekt deklariert", 1,
                JUnitTestRef.ofClass(() -> H8_1._1.class)
            )
        ).build();

    private static final Criterion H1_2 = Criterion.builder()
        .shortDescription("\"Hello World\": Auf den Schultern von Riesen")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Implementierung des Strings \"Hello World\" via. Klasse HelloWorld und Lambda ist korrekt", 1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> H8_1._2.class.getDeclaredMethod("testClass")),
                    JUnitTestRef.ofMethod(() -> H8_1._2.class.getDeclaredMethod("testLambda"))
                )
            ),
            criterion("Das Lambda ist nicht in Kurzform", -1,
                JUnitTestRef.ofMethod(() -> H8_1._2.class.getDeclaredMethod("requirements"))
            )
        ).build();

    private static final Criterion H1 = Criterion.builder()
        .shortDescription("H8.1 | Nullstellige Operationen: Big Bang")
        .minPoints(0)
        .addChildCriteria(H1_1, H1_2)
        .build();

    private static final Criterion H2_1 = Criterion.builder()
        .shortDescription("H8.2.1 | Functional Interface: Actio und Reactio ")
        .minPoints(0)
        .addChildCriteria(
            criterion("Das Interface MyStringFunction und die Methode apply sind korrekt deklariert", 1,
                JUnitTestRef.ofClass(() -> H8_2._1.class)
            )
        ).build();

    private static final Criterion H2_2 = Criterion.builder()
        .shortDescription("H8.2.2 | heading: Das Hashtag der Wissenschaft")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Heading-Implementierungen via. Klasse Heading und Methode heading sind korrekt", 1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> H8_2._2.class.getDeclaredMethod("testClass")),
                    JUnitTestRef.ofMethod(() -> H8_2._2.class.getDeclaredMethod("testMethod"))
                )
            ),
            criterion("Die Heading-Implementierung via. anonyme Klasse ist korrekt", 1,
                JUnitTestRef.ofMethod(() -> H8_2._2.class.getDeclaredMethod("testAnon"))
            ),
            criterion("Die Heading-Implementierungen via. Lambda und Methodenreferenz sind korrekt", 1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> H8_2._2.class.getDeclaredMethod("testLambda")),
                    JUnitTestRef.ofMethod(() -> H8_2._2.class.getDeclaredMethod("testRef"))
                )
            ),
            criterion("Das Lambda ist nicht in Kurzform", -1,
                JUnitTestRef.ofMethod(() -> H8_2._2.class.getDeclaredMethod("requirements"))
            )
        ).build();

    private static final Criterion H2_3 = Criterion.builder()
        .shortDescription("H8.2.3| bold: Wenn Strings anfangen, wichtig zu tun")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Bold-Implementierungen via. Klasse Bold und Methode bold sind korrekt", 1,
                JUnitTestRef.ofClass(() -> H8_2._3.class)
            )
        ).build();

    private static final Criterion H2_4 = Criterion.builder()
        .shortDescription("H8.2.4| italic: Krümmung der Raumzeit ohne Löcher")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Klasse Italic ist korrekt implementiert", 1,
                JUnitTestRef.ofClass(() -> H8_2._4.class)
            )
        ).build();

    private static final Criterion H2 = Criterion.builder()
        .shortDescription("H8.2 | Einstellige Operationen: Die erste Wechselwirkung")
        .minPoints(0)
        .addChildCriteria(H2_1, H2_2, H2_3, H2_4)
        .build();

    private static final Criterion H3_1 = Criterion.builder()
        .shortDescription("H8.3.1 | Functional Interface: Zwei Operanden betreten den Raum")
        .minPoints(0)
        .addChildCriteria(
            criterion("Das Interface MyStringBiFunction und die Methode apply sind korrekt deklariert", 1,
                JUnitTestRef.ofClass(() -> H8_3._1.class)
            )
        ).build();

    private static final Criterion H3_2 = Criterion.builder()
        .shortDescription("H8.3.2 | concat: Makroskopische Verkettung")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Konkatenation-Implementierungen via. Klasse Concat und Methode concat sind korrekt", 1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> H8_3._2.class.getDeclaredMethod("testClass")),
                    JUnitTestRef.ofMethod(() -> H8_3._2.class.getDeclaredMethod("testMethod"))
                )
            ),
            criterion("Die Konkatenation-Implementierungen via. Lambda, Methodenreferenz und anonyme Klasse sind korrekt", 1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> H8_3._2.class.getDeclaredMethod("testLambda")),
                    JUnitTestRef.ofMethod(() -> H8_3._2.class.getDeclaredMethod("testRef")),
                    JUnitTestRef.ofMethod(() -> H8_3._2.class.getDeclaredMethod("testRef"))
                )
            ),
            criterion("Das Lambda ist nicht in Langform", -1,
                JUnitTestRef.ofMethod(() -> H8_3._2.class.getDeclaredMethod("requirements"))
            )
        ).build();

    private static final Criterion H3_3 = Criterion.builder()
        .shortDescription("H8.3.3 | replaceOLD: Geschichte wird überschrieben")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Implementierungen der replaceOLD-Operation via. Klasse ReplaceOLD, Methode replaceOLD und Methodenreferenz sind korrekt", 1,
                JUnitTestRef.ofClass(() -> H8_3._3.class)
            )
        ).build();

    private static final Criterion H3_4 = Criterion.builder()
        .shortDescription("H8.3.4 | replace: Lokale Realitätstheorie")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Implementierungen der replace-Operation via. anonyme Klasse und Lambda sind korrekt", 1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> H8_3._4.class.getDeclaredMethod("testAnon")),
                    JUnitTestRef.ofMethod(() -> H8_3._4.class.getDeclaredMethod("testLambda"))
                )
            ),
            criterion("Das Lambda ist nicht in Langform", -1,
                JUnitTestRef.ofMethod(() -> H8_3._4.class.getDeclaredMethod("requirements"))
            )
        ).build();

    private static final Criterion H3 = Criterion.builder()
        .shortDescription("H8.3 | Zweistellige Operationen: Paarbindung in der Stringdomäne")
        .minPoints(0)
        .addChildCriteria(H3_1, H3_2, H3_3, H3_4)
        .build();

    private static final Criterion H4_1 = Criterion.builder()
        .shortDescription("H8.4.1 | Functional Interface: Theory of Everything")
        .minPoints(0)
        .addChildCriteria(
            criterion("Das Interface MyStrinVariadicFunction und die Methode apply sind korrekt deklariert", 1,
                JUnitTestRef.ofClass(() -> H8_4._1.class)
            )
        ).build();

    private static final Criterion H4_2 = Criterion.builder()
        .shortDescription("H8.4.2 | acronym: Ein Titel findet sich nicht von allein")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Akronym-Implementierungen via. Klasse Acronym und Methode acronym sind korrekt", 1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> H8_4._2.class.getDeclaredMethod("testClass")),
                    JUnitTestRef.ofMethod(() -> H8_4._2.class.getDeclaredMethod("testMethod"))
                )
            ),
            criterion("Die Akronym-Implementierung via. Lambda und Methodenreferenz ist korrekt", 1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> H8_4._2.class.getDeclaredMethod("testLambda")),
                    JUnitTestRef.ofMethod(() -> H8_4._2.class.getDeclaredMethod("testRef"))
                )
            ),
            criterion("Das Lambda ist nicht in Langform", -1,
                JUnitTestRef.ofMethod(() -> H8_4._2.class.getDeclaredMethod("requirements"))
            )
        ).build();

    private static final Criterion H4_3 = Criterion.builder()
        .shortDescription("H8.4.3 | joinWithSpaces: Kollaps vieler Wörter zu einem Zustand")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Implementierungen der JoinWithSpaces-Operation via. Klasse JoinWithSpaces, Methode joinWithSpaces und Methodenreferenz sind korrekt", 1,
                JUnitTestRef.ofClass(() -> H8_4._3.class)
            )
        ).build();

    private static final Criterion H4_4 = Criterion.builder()
        .shortDescription("H8.4.4 | join: Trennzeichen als Fundamentalkonstante")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die Join-Implementierungen via. anonyme Klasse und Lambda sind korrekt", 1,
                JUnitTestRef.and(
                    JUnitTestRef.ofMethod(() -> H8_4._4.class.getDeclaredMethod("testAnon")),
                    JUnitTestRef.ofMethod(() -> H8_4._4.class.getDeclaredMethod("testLambda"))
                )
            ),
            criterion("Das Lambda ist nicht in Langform", -1,
                JUnitTestRef.ofMethod(() -> H8_4._4.class.getDeclaredMethod("requirements"))
            )
        ).build();

    private static final Criterion H4 = Criterion.builder()
        .shortDescription("H8.4 | Mehrstellige Operationen: Vielteilchenphysik für Strings")
        .minPoints(0)
        .addChildCriteria(H4_1, H4_2, H4_3, H4_4)
        .build();

    private static final Criterion H5_1 = Criterion.builder()
        .shortDescription("H8.5.1 | Unary Node: Ein Zustand, eine Änderung")
        .minPoints(0)
        .addChildCriteria(
            criterion("evaluate gibt das korrekte Ergebnis zurück", 1,
                JUnitTestRef.ofClass(() -> H8_5._1.class)
            )
        ).build();

    private static final Criterion H5_2 = Criterion.builder()
        .shortDescription("H8.5.2 | Binary Node: Die klassische Zweikörpernäherung")
        .minPoints(0)
        .addChildCriteria(
            criterion("evaluate gibt das korrekte Ergebnis zurück wenn der linke und rechte Operand gleich sind", 1,
                JUnitTestRef.ofMethod(() -> H8_5._2.class.getDeclaredMethod("testSame"))
            ),
            criterion("evaluate gibt das korrekte Ergebnis zurück wenn der linke und rechte Operand nicht gleich sind", 1,
                JUnitTestRef.ofMethod(() -> H8_5._2.class.getDeclaredMethod("testDiff"))
            )
        ).build();

    private static final Criterion H5_3 = Criterion.builder()
        .shortDescription("H8.5.3 | Variadic Node: Dreikörperproblem")
        .minPoints(0)
        .addChildCriteria(
            criterion("evaluate gibt das korrekte Ergebnis zurück wenn alle Operanden gleich sind", 1,
                JUnitTestRef.ofMethod(() -> H8_5._3.class.getDeclaredMethod("testSame"))
            ),
            criterion("evaluate gibt das korrekte Ergebnis zurück wenn alle Operanden unterschiedlich sind", 1,
                JUnitTestRef.ofMethod(() -> H8_5._3.class.getDeclaredMethod("testDiff"))
            )
        ).build();

    private static final Criterion H5_4 = Criterion.builder()
        .shortDescription("H8.5.4 | forEachNode: Teilchenverschränkung")
        .minPoints(0)
        .addChildCriteria(
            criterion("forEachNode erstellt ein Array an Nodes, das die Länge des übergebenen Arrays hat", 1,
                JUnitTestRef.ofMethod(() -> H8_5._4.class.getDeclaredMethod("testLen"))
            ),
            criterion("Alle Nodes des Rückgabearrays wenden die übergebene Funktion an", 1,
                JUnitTestRef.ofMethod(() -> H8_5._4.class.getDeclaredMethod("testFn"))
            ),
            criterion("forEachNode verwendet jede Node des Eingabearrays genau einmal", 1,
                JUnitTestRef.ofMethod(() -> H8_5._4.class.getDeclaredMethod("testNodes"))
            )
        ).build();

    private static final Criterion H5 = Criterion.builder()
        .shortDescription("H8.5 | Baum Nodes: Stringmodelle in freier Wildbahn")
        .minPoints(0)
        .addChildCriteria(H5_1, H5_2, H5_3, H5_4)
        .build();

    private static final Criterion H6_1 = Criterion.builder()
        .shortDescription("H8.6.1 | Paper-Titel: Titelbildung mit akademischer Gravitation")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die zurückgegebene Node erstellt das korrekte Akronym des Titels", 1,
                JUnitTestRef.ofMethod(() -> H8_6._1.class.getDeclaredMethod("testAcronym"))
            ),
            criterion("Die zurückgegebene Node formatiert den kompletten Titel korrekt", 1,
                JUnitTestRef.ofMethod(() -> H8_6._1.class.getDeclaredMethod("test"))
            )
        ).build();

    private static final Criterion H6_2 = Criterion.builder()
        .shortDescription("H8.6.2 | Komplettes Paper: Das komplette Paper in Stringraumzeit")
        .minPoints(0)
        .addChildCriteria(
            criterion("Die zurückgegebene Node formatiert den Titel korrekt", 1,
                JUnitTestRef.ofMethod(() -> H8_6._2.class.getDeclaredMethod("testTitle"))
            ),
            criterion("Die zurückgegebene Node formatiert die Autoren korrekt", 1,
                JUnitTestRef.ofMethod(() -> H8_6._2.class.getDeclaredMethod("testAuthors"))
            ),
            criterion("Die zurückgegebene Node formatiert die Textsektionen korrekt", 1,
                JUnitTestRef.ofMethod(() -> H8_6._2.class.getDeclaredMethod("testText"))
            ),
            criterion("Die zurückgegebene Node setzt Titel, Autoren und Textsektion richtig zusammen", 1,
                JUnitTestRef.ofMethod(() -> H8_6._2.class.getDeclaredMethod("testCombination"))
            )
        ).build();

    private static final Criterion H6 = Criterion.builder()
        .shortDescription("H8.6 | Paper formatieren: Stringtheorie wird zitierfähig")
        .minPoints(0)
        .addChildCriteria(H6_1, H6_2)
        .build();

    private static final Rubric RUBRIC = Rubric.builder()
        .title("H08 | Stringtheorie für Anfänger mit Klebestiften")
        .addChildCriteria(H1, H2, H3, H4, H5, H6)
        .build();

    @Override
    public Rubric getRubric() {
        return RUBRIC;
    }
}
