package h08;

import com.google.common.base.Suppliers;
import h08.nodesSimple.*;
import kotlin.Pair;
import org.tudalgo.algoutils.tutor.general.match.MatchingUtils;
import org.tudalgo.algoutils.tutor.general.reflections.*;

import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Links {

    private static final double MIN_SIMILARITY = 0.85;
    private static final Set<String> TEST_CLASSES = Set.of(
        "h08.functions.MyDoubleArrayFunctionTests",
        "h08.functions.MyDoubleBiFunctionTests",
        "h08.functions.MyDoubleFunctionTests",
        "h08.functions.MyDoubleSupplierTests",
        "h08.implementations.MyDoubleArrayFunctionImplementationTests",
        "h08.implementations.MyDoubleBiFunctionImplementationTests",
        "h08.implementations.MyDoubleFunctionImplementationTests",
        "h08.nodes.ArrayNodeTests",
        "h08.nodes.BinaryNodeTests",
        "h08.nodes.ChainNodeTests",
        "h08.nodes.UnaryNodeTests",
        "h08.H08_RubricProviderPrivate",
        "h08.HeronTests",
        "h08.Links",
        "h08.MyChainedFunctionTests",
        "h08.TestUtils"
    );
    private static final Set<Class<?>> CLASSES = getClasses();

    // h08.functions

    public static final Supplier<TypeLink> MY_DOUBLE_SUPPLIER_LINK = Suppliers.memoize(() ->
        typeLinkForClassName("h08.functions.MyDoubleSupplier"));
    public static final Supplier<MethodLink> MY_DOUBLE_SUPPLIER_GET_LINK = Suppliers.memoize(() ->
        methodLinkForMethod(MY_DOUBLE_SUPPLIER_LINK, "get"));

    public static final Supplier<TypeLink> MY_DOUBLE_FUNCTION_LINK = Suppliers.memoize(() ->
        typeLinkForClassName("h08.functions.MyDoubleFunction"));
    public static final Supplier<MethodLink> MY_DOUBLE_FUNCTION_APPLY_LINK = Suppliers.memoize(() ->
        methodLinkForMethod(MY_DOUBLE_FUNCTION_LINK, "apply", double.class));

    public static final Supplier<TypeLink> MY_DOUBLE_BI_FUNCTION_LINK = Suppliers.memoize(() ->
        typeLinkForClassName("h08.functions.MyDoubleBiFunction"));
    public static final Supplier<MethodLink> MY_DOUBLE_BI_FUNCTION_APPLY_LINK = Suppliers.memoize(() ->
        methodLinkForMethod(MY_DOUBLE_BI_FUNCTION_LINK, "apply", double.class, double.class));

    public static final Supplier<TypeLink> MY_DOUBLE_ARRAY_FUNCTION_LINK = Suppliers.memoize(() ->
        typeLinkForClassName("h08.functions.MyDoubleArrayFunction"));
    public static final Supplier<MethodLink> MY_DOUBLE_ARRAY_FUNCTION_APPLY_LINK = Suppliers.memoize(() ->
        methodLinkForMethod(MY_DOUBLE_ARRAY_FUNCTION_LINK, "apply", double[].class));

    // h08.implementations

    public static final Supplier<TypeLink> SQR_LINK = Suppliers.memoize(() ->
        typeLinkForClassName("h08.implementations.Sqr"));
    public static final Supplier<ConstructorLink> SQR_CONSTRUCTOR_LINK = Suppliers.memoize(() ->
        constructorLinkForConstructor(SQR_LINK));
    public static final Supplier<MethodLink> SQR_APPLY_LINK = Suppliers.memoize(() ->
        methodLinkForMethod(SQR_LINK, "apply", double.class));

    public static final Supplier<TypeLink> SUB_LINK = Suppliers.memoize(() ->
        typeLinkForClassName("h08.implementations.Sub"));
    public static final Supplier<ConstructorLink> SUB_CONSTRUCTOR_LINK = Suppliers.memoize(() ->
        constructorLinkForConstructor(SUB_LINK));
    public static final Supplier<MethodLink> SUB_APPLY_LINK = Suppliers.memoize(() ->
        methodLinkForMethod(SUB_LINK, "apply", double.class, double.class));

    public static final Supplier<TypeLink> PROD_LINK = Suppliers.memoize(() ->
        typeLinkForClassName("h08.implementations.Prod"));
    public static final Supplier<ConstructorLink> PROD_CONSTRUCTOR_LINK = Suppliers.memoize(() ->
        constructorLinkForConstructor(PROD_LINK));
    public static final Supplier<MethodLink> PROD_APPLY_LINK = Suppliers.memoize(() ->
        methodLinkForMethod(PROD_LINK, "apply", double[].class));

    // h08.nodes

    public static final Supplier<ConstructorLink> UNARY_NODE_CONSTRUCTOR_LINK = Suppliers.memoize(() ->
        constructorLinkForConstructor(() -> BasicTypeLink.of(UnaryNode.class), MY_DOUBLE_FUNCTION_LINK.get().reflection(), Node.class));

    public static final Supplier<ConstructorLink> BINARY_NODE_CONSTRUCTOR_LINK = Suppliers.memoize(() ->
        constructorLinkForConstructor(() -> BasicTypeLink.of(BinaryNode.class), MY_DOUBLE_BI_FUNCTION_LINK.get().reflection(), Node.class, Node.class));

    public static final Supplier<ConstructorLink> ARRAY_NODE_CONSTRUCTOR_LINK = Suppliers.memoize(() ->
        constructorLinkForConstructor(() -> BasicTypeLink.of(VariadicNode.class), MY_DOUBLE_ARRAY_FUNCTION_LINK.get().reflection(), Node[].class));

    public static final Supplier<ConstructorLink> CHAIN_NODE_CONSTRUCTOR_LINK = Suppliers.memoize(() ->
        constructorLinkForConstructor(() -> BasicTypeLink.of(ChainNode.class), Node.class, MY_DOUBLE_FUNCTION_LINK.get().reflection().arrayType()));

    // Simple signature matchers

    private static Set<Class<?>> getClasses() {
        try {
            return Arrays.stream(ReflectUtils.getClassesRecursive("h08"))
                .filter(clazz -> !TEST_CLASSES.contains(clazz.getName()))
                .collect(Collectors.toUnmodifiableSet());
        } catch (IOException e) {
            throw new RuntimeException(e); // not gonna happen
        }
    }

    private static TypeLink typeLinkForClassName(String className) {
        return CLASSES.stream()
            .map(clazz -> new Pair<>(clazz, MatchingUtils.similarity(className, clazz.getName())))
            .filter(pair -> pair.getSecond() >= MIN_SIMILARITY)
            .sorted(Comparator.comparingDouble((Pair<?, Double> pair) -> pair.getSecond()).reversed())
            .map(Pair::getFirst)
            .findFirst()
            .map(BasicTypeLink::of)
            .orElse(null);
    }

    private static ConstructorLink constructorLinkForConstructor(Supplier<TypeLink> typeLink, Class<?>... paramTypes) {
        return Optional.ofNullable(typeLink.get())
            .map(TypeLink::reflection)
            .flatMap(type -> Stream.concat(Arrays.stream(type.getConstructors()), Arrays.stream(type.getDeclaredConstructors()))
                .distinct()
                .filter(method -> Arrays.equals(method.getParameterTypes(), paramTypes))
                .findAny())
            .map(BasicConstructorLink::of)
            .orElse(null);
    }

    private static MethodLink methodLinkForMethod(Supplier<TypeLink> typeLink, String name, Class<?>... paramTypes) {
        return Optional.ofNullable(typeLink.get())
            .map(TypeLink::reflection)
            .flatMap(type -> Stream.concat(Arrays.stream(type.getMethods()), Arrays.stream(type.getDeclaredMethods()))
                .distinct()
                .filter(method -> MatchingUtils.similarity(name, method.getName()) >= MIN_SIMILARITY)
                .filter(method -> Arrays.equals(method.getParameterTypes(), paramTypes))
                .findAny())
            .map(BasicMethodLink::of)
            .orElse(null);
    }
}
