import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Java Koans: Fundamentals
 *
 * Replace __ with the correct values to make all assertions pass.
 * Do not change the assertions themselves.
 * Think about WHY each answer is what it is.
 */
public class JavaFundamentalsKoans {

  // Placeholder methods that fail until replaced with actual values
  private static int __() {
    throw new AssertionError("Replace __ with the correct integer value!");
  }

  private static double __d() {
    throw new AssertionError("Replace __d with the correct double value!");
  }

  private static String __s() {
    throw new AssertionError("Replace __s with the correct String value!");
  }

  private static boolean __b() {
    throw new AssertionError("Replace __b with the correct boolean value!");
  }

  private static Object __o() {
    throw new AssertionError("Replace __o with the correct value!");
  }
  // ========== PRIMITIVES ==========

  @Test
  public void integerAddition() {
    int result = 1 + 1;
    assertEquals(__(), result);
  }

  @Test
  public void integerDivision() {
    int result = 5 / 2;
    assertEquals(__(), result);
    // Why is this the result? What happened to the remainder?
  }

  @Test
  public void floatingPointDivision() {
    double result = 5.0 / 2;
    assertEquals(__d(), result, 0.01);
    // How is this different from integer division?
  }

  @Test
  public void integerOverflow() {
    int maxInt = Integer.MAX_VALUE;
    int result = maxInt + 1;
    assertEquals(__(), result);
    // What happens when you exceed the maximum value?
  }

  @Test
  public void typePromotion() {
    int a = 5;
    double b = 2.0;
    double result = a / b;
    assertEquals(__d(), result, 0.01);
    // What type does the result become?
  }

  // ========== STRINGS ==========

  @Test
  public void stringConcatenation() {
    String result = "Hello" + " " + "World";
    assertEquals(__s(), result);
  }

  @Test
  public void stringWithNumbers() {
    String result = "Java" + 8;
    assertEquals(__s(), result);
  }

  @Test
  public void stringEquality() {
    String a = "Hello";
    String b = "Hello";
    boolean result = (a == b);
    assertEquals(__b(), result);
    // Why does == work here?
  }

  @Test
  public void stringEqualityWithNew() {
    String a = new String("Hello");
    String b = new String("Hello");
    boolean result = (a == b);
    assertEquals(__b(), result);
    // Why is this different from the previous koan?
  }

  @Test
  public void stringEqualsMethod() {
    String a = new String("Hello");
    String b = new String("Hello");
    boolean result = a.equals(b);
    assertEquals(__b(), result);
    // What's the difference between == and .equals() for Strings?
  }

  @Test
  public void stringImmutability() {
    String original = "Hello";
    original.toUpperCase();
    assertEquals(__s(), original);
    // Why didn't the string change?
  }

  @Test
  public void stringImmutabilityFixed() {
    String original = "Hello";
    String modified = original.toUpperCase();
    assertEquals(__s(), modified);
  }

  // ========== NULL ==========

  @Test
  public void nullReference() {
    String str = null;
    assertEquals(__o(), str);
  }

  @Test
  public void nullEquality() {
    String a = null;
    String b = null;
    boolean result = (a == b);
    assertEquals(__b(), result);
  }

  @Test
  public void nullNotEqualToString() {
    String a = null;
    String b = "Hello";
    boolean result = (a == b);
    assertEquals(__b(), result);
  }

  // ========== OBJECTS ==========

  @Test
  public void objectReferenceEquality() {
    Object a = new Object();
    Object b = a;
    boolean result = (a == b);
    assertEquals(__b(), result);
    // What does == compare for objects?
  }

  @Test
  public void objectReferenceInequality() {
    Object a = new Object();
    Object b = new Object();
    boolean result = (a == b);
    assertEquals(__b(), result);
    // Even though both are "new Object()", why are they not equal?
  }

  // ========== ARRAYS ==========

  @Test
  public void arrayLength() {
    int[] numbers = { 1, 2, 3, 4, 5 };
    assertEquals(__(), numbers.length);
  }

  @Test
  public void arrayIndexing() {
    int[] numbers = { 10, 20, 30, 40 };
    assertEquals(__(), numbers[0]);
    assertEquals(__(), numbers[2]);
  }

  @Test
  public void arrayLastElement() {
    int[] numbers = { 5, 10, 15, 20 };
    int lastIndex = numbers.length - 1;
    assertEquals(__(), numbers[lastIndex]);
    // Why do we need "length - 1"?
  }

  @Test
  public void arrayEquality() {
    int[] a = { 1, 2, 3 };
    int[] b = { 1, 2, 3 };
    boolean result = (a == b);
    assertEquals(__b(), result);
    // What does == compare for arrays?
  }

  // ========== BOOLEAN LOGIC ==========

  @Test
  public void booleanAnd() {
    boolean result = true && false;
    assertEquals(__b(), result);
  }

  @Test
  public void booleanOr() {
    boolean result = true || false;
    assertEquals(__b(), result);
  }

  @Test
  public void booleanNot() {
    boolean result = !true;
    assertEquals(__b(), result);
  }

  @Test
  public void comparisonOperators() {
    boolean result1 = (5 > 3);
    boolean result2 = (5 < 3);
    boolean result3 = (5 == 5);

    assertEquals(__b(), result1);
    assertEquals(__b(), result2);
    assertEquals(__b(), result3);
  }

  // ========== TYPE CASTING ==========

  @Test
  public void explicitCasting() {
    double d = 3.7;
    int i = (int) d;
    assertEquals(__(), i);
    // What happens to the decimal part?
  }

  @Test
  public void charToInt() {
    char c = 'A';
    int i = (int) c;
    assertEquals(__(), i);
    // What does this number represent?
  }

  // ========== WRAPPER CLASSES ==========

  @Test
  public void autoboxing() {
    int primitive = 42;
    Integer wrapper = primitive;
    assertEquals(__(), wrapper.intValue());
    // What is autoboxing?
  }

  @Test
  public void unboxing() {
    Integer wrapper = 100;
    int primitive = wrapper;
    assertEquals(__(), primitive);
  }

  @Test
  public void wrapperEquality() {
    Integer a = 127;
    Integer b = 127;
    boolean result = (a == b);
    assertEquals(__b(), result);
    // This might surprise you!
  }

  @Test
  public void wrapperEqualityLargeNumbers() {
    Integer a = 128;
    Integer b = 128;
    boolean result = (a == b);
    assertEquals(__b(), result);
    // Why is this different from the previous koan?
    // Hint: Integer caching
  }

  // ========== FINAL CHALLENGE ==========

  @Test
  public void stringPooling() {
    String a = "Java";
    String b = "Java";
    String c = new String("Java");

    boolean ab = (a == b);
    boolean ac = (a == c);
    boolean acEquals = a.equals(c);

    assertEquals(__b(), ab);
    assertEquals(__b(), ac);
    assertEquals(__b(), acEquals);
    // Understand the difference between the string pool and heap objects
  }
}
