import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest1 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test501");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService2.getEventRegistrationCount("");
        java.lang.String str7 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        boolean boolean9 = cancelRegistrationService2.isValidEventId("hi!");
        int int10 = cancelRegistrationService2.getTotalRegistrations();
        boolean boolean13 = cancelRegistrationService2.checkRegistration("Invalid Student ID!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test502");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean12 = registrationRepository0.removeRegistration("hi!", "Invalid Student ID!");
        boolean boolean15 = registrationRepository0.isRegistered("hi!", "");
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test503");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.isRegistered("", "");
        boolean boolean14 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test504");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        int int9 = registrationRepository0.getTotalRegistrations();
        int int11 = registrationRepository0.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test505");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        int int8 = cancelRegistrationService6.getEventRegistrationCount("Invalid Student ID!");
        int int10 = cancelRegistrationService6.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test506");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int12 = registrationRepository0.getTotalRegistrations();
        int int14 = registrationRepository0.getEventRegistrationCount("");
        boolean boolean17 = registrationRepository0.isRegistered("hi!", "");
        int int19 = registrationRepository0.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test507");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean11 = registrationRepository0.isRegistered("Invalid Student ID!", "");
        boolean boolean14 = registrationRepository0.isRegistered("", "");
        boolean boolean17 = registrationRepository0.removeRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean20 = registrationRepository0.removeRegistration("hi!", "Invalid Student ID!");
        boolean boolean23 = registrationRepository0.removeRegistration("hi!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test508");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean10 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        int int11 = registrationRepository0.getTotalRegistrations();
        int int12 = registrationRepository0.getTotalRegistrations();
        boolean boolean15 = registrationRepository0.addRegistration("Invalid Student ID!", "");
        business.CancelRegistrationService cancelRegistrationService16 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean19 = cancelRegistrationService16.checkRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test509");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        int int7 = registrationRepository0.getEventRegistrationCount("");
        int int9 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int13 = cancelRegistrationService11.getEventRegistrationCount("Invalid Student ID!");
        java.lang.String str16 = cancelRegistrationService11.cancelRegistration("hi!", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Invalid Student ID!" + "'", str16, "Invalid Student ID!");
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test510");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = registrationRepository0.removeRegistration("hi!", "hi!");
        boolean boolean18 = registrationRepository0.isRegistered("", "hi!");
        boolean boolean21 = registrationRepository0.addRegistration("Invalid Student ID!", "");
        int int23 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean26 = registrationRepository0.addRegistration("", "Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        java.lang.Class<?> wildcardClass28 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test511");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = registrationRepository0.removeRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService16 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean18 = cancelRegistrationService16.isValidStudentId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test512");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        int int7 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        int int8 = registrationRepository0.getTotalRegistrations();
        boolean boolean11 = registrationRepository0.removeRegistration("", "");
        int int12 = registrationRepository0.getTotalRegistrations();
        boolean boolean15 = registrationRepository0.addRegistration("Invalid Student ID!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test513");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int12 = registrationRepository0.getTotalRegistrations();
        int int14 = registrationRepository0.getEventRegistrationCount("");
        boolean boolean17 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean20 = registrationRepository0.removeRegistration("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test514");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        int int9 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        int int12 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean15 = registrationRepository0.addRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test515");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean17 = registrationRepository0.isRegistered("", "");
        boolean boolean20 = registrationRepository0.isRegistered("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test516");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        int int7 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean10 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean13 = registrationRepository0.addRegistration("", "");
        int int15 = registrationRepository0.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test517");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        int int11 = registrationRepository0.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test518");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        int int12 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService13 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        boolean boolean17 = registrationRepository0.addRegistration("Invalid Student ID!", "");
        boolean boolean20 = registrationRepository0.addRegistration("hi!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test519");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        int int9 = cancelRegistrationService3.getEventRegistrationCount("");
        boolean boolean11 = cancelRegistrationService3.isValidEventId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test520");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean13 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService14 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean17 = registrationRepository0.removeRegistration("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test521");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("hi!", "Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        int int8 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test522");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        int int16 = cancelRegistrationService15.getTotalRegistrations();
        int int17 = cancelRegistrationService15.getTotalRegistrations();
        boolean boolean19 = cancelRegistrationService15.isValidStudentId("hi!");
        boolean boolean22 = cancelRegistrationService15.checkRegistration("", "");
        java.lang.String str25 = cancelRegistrationService15.cancelRegistration("", "hi!");
        java.lang.String str28 = cancelRegistrationService15.cancelRegistration("hi!", "");
        boolean boolean31 = cancelRegistrationService15.checkRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "Invalid Student ID!" + "'", str25, "Invalid Student ID!");
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "Invalid Student ID!" + "'", str28, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test523");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        java.lang.String str7 = cancelRegistrationService3.cancelRegistration("", "");
        int int8 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean11 = cancelRegistrationService3.checkRegistration("hi!", "");
        int int13 = cancelRegistrationService3.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test524");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        int int7 = registrationRepository0.getEventRegistrationCount("");
        int int9 = registrationRepository0.getEventRegistrationCount("hi!");
        int int10 = registrationRepository0.getTotalRegistrations();
        int int11 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str15 = cancelRegistrationService12.cancelRegistration("", "");
        int int16 = cancelRegistrationService12.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Invalid Student ID!" + "'", str15, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 1 + "'", int16 == 1);
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test525");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.removeRegistration("Invalid Student ID!", "hi!");
        int int15 = registrationRepository0.getTotalRegistrations();
        boolean boolean18 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService19 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str22 = cancelRegistrationService19.cancelRegistration("", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "Invalid Student ID!" + "'", str22, "Invalid Student ID!");
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test526");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = cancelRegistrationService3.checkRegistration("hi!", "hi!");
        boolean boolean9 = cancelRegistrationService3.checkRegistration("Invalid Student ID!", "");
        int int10 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean12 = cancelRegistrationService3.isValidStudentId("hi!");
        boolean boolean15 = cancelRegistrationService3.checkRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test527");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        int int8 = registrationRepository0.getTotalRegistrations();
        registrationRepository0.displayRegistrations();
        java.lang.Class<?> wildcardClass10 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test528");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean9 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean12 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        int int14 = registrationRepository0.getEventRegistrationCount("");
        java.lang.Class<?> wildcardClass15 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test529");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean9 = cancelRegistrationService6.checkRegistration("", "Invalid Student ID!");
        boolean boolean11 = cancelRegistrationService6.isValidStudentId("hi!");
        boolean boolean13 = cancelRegistrationService6.isValidStudentId("hi!");
        boolean boolean16 = cancelRegistrationService6.checkRegistration("", "Invalid Student ID!");
        boolean boolean18 = cancelRegistrationService6.isValidStudentId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test530");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean12 = registrationRepository0.removeRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean15 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        int int18 = registrationRepository0.getEventRegistrationCount("");
        int int20 = registrationRepository0.getEventRegistrationCount("");
        int int22 = registrationRepository0.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test531");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean13 = registrationRepository0.isRegistered("hi!", "");
        boolean boolean16 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test532");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str7 = cancelRegistrationService4.cancelRegistration("hi!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test533");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        int int7 = registrationRepository0.getEventRegistrationCount("");
        int int9 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int13 = cancelRegistrationService11.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test534");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        int int7 = cancelRegistrationService2.getEventRegistrationCount("");
        boolean boolean10 = cancelRegistrationService2.checkRegistration("hi!", "Invalid Student ID!");
        boolean boolean12 = cancelRegistrationService2.isValidEventId("Invalid Student ID!");
        int int14 = cancelRegistrationService2.getEventRegistrationCount("hi!");
        int int16 = cancelRegistrationService2.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean18 = cancelRegistrationService2.isValidStudentId("hi!");
        java.lang.String str21 = cancelRegistrationService2.cancelRegistration("Invalid Student ID!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Invalid Student ID!" + "'", str21, "Invalid Student ID!");
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test535");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = registrationRepository0.removeRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService16 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService17 = new business.CancelRegistrationService(registrationRepository0);
        int int19 = cancelRegistrationService17.getEventRegistrationCount("hi!");
        boolean boolean21 = cancelRegistrationService17.isValidEventId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test536");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean12 = registrationRepository0.removeRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean15 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        boolean boolean18 = registrationRepository0.removeRegistration("", "");
        boolean boolean21 = registrationRepository0.removeRegistration("", "hi!");
        boolean boolean24 = registrationRepository0.isRegistered("Invalid Student ID!", "hi!");
        business.CancelRegistrationService cancelRegistrationService25 = new business.CancelRegistrationService(registrationRepository0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test537");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        int int7 = registrationRepository0.getEventRegistrationCount("");
        int int9 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean13 = registrationRepository0.addRegistration("hi!", "hi!");
        boolean boolean16 = registrationRepository0.isRegistered("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test538");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        boolean boolean9 = cancelRegistrationService3.isValidStudentId("");
        boolean boolean12 = cancelRegistrationService3.checkRegistration("hi!", "hi!");
        java.lang.String str15 = cancelRegistrationService3.cancelRegistration("Invalid Student ID!", "hi!");
        boolean boolean18 = cancelRegistrationService3.checkRegistration("hi!", "");
        boolean boolean20 = cancelRegistrationService3.isValidStudentId("Invalid Student ID!");
        java.lang.String str23 = cancelRegistrationService3.cancelRegistration("Invalid Student ID!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Invalid Student ID!" + "'", str15, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "Invalid Student ID!" + "'", str23, "Invalid Student ID!");
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test539");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        int int10 = registrationRepository0.getTotalRegistrations();
        int int12 = registrationRepository0.getEventRegistrationCount("");
        boolean boolean15 = registrationRepository0.addRegistration("", "hi!");
        boolean boolean18 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test540");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = registrationRepository0.removeRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService16 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test541");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean12 = registrationRepository0.isRegistered("", "");
        business.CancelRegistrationService cancelRegistrationService13 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = cancelRegistrationService13.isValidEventId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test542");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean12 = cancelRegistrationService10.isValidEventId("hi!");
        boolean boolean14 = cancelRegistrationService10.isValidStudentId("");
        int int16 = cancelRegistrationService10.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test543");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean13 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService14 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean17 = cancelRegistrationService14.checkRegistration("", "hi!");
        boolean boolean19 = cancelRegistrationService14.isValidEventId("hi!");
        int int20 = cancelRegistrationService14.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test544");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = registrationRepository0.removeRegistration("hi!", "hi!");
        boolean boolean18 = registrationRepository0.isRegistered("", "hi!");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService20 = new business.CancelRegistrationService(registrationRepository0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test545");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean12 = registrationRepository0.removeRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean15 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService17 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean19 = cancelRegistrationService17.isValidEventId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test546");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        int int14 = cancelRegistrationService12.getEventRegistrationCount("hi!");
        boolean boolean17 = cancelRegistrationService12.checkRegistration("hi!", "hi!");
        int int19 = cancelRegistrationService12.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test547");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str7 = cancelRegistrationService4.cancelRegistration("", "hi!");
        boolean boolean9 = cancelRegistrationService4.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService4.isValidStudentId("hi!");
        java.lang.String str14 = cancelRegistrationService4.cancelRegistration("", "");
        boolean boolean16 = cancelRegistrationService4.isValidEventId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Invalid Student ID!" + "'", str14, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test548");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str7 = cancelRegistrationService4.cancelRegistration("", "hi!");
        boolean boolean9 = cancelRegistrationService4.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService4.isValidEventId("");
        boolean boolean13 = cancelRegistrationService4.isValidEventId("Invalid Student ID!");
        java.lang.String str16 = cancelRegistrationService4.cancelRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Invalid Student ID!" + "'", str16, "Invalid Student ID!");
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test549");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean13 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        boolean boolean17 = registrationRepository0.isRegistered("Invalid Student ID!", "hi!");
        boolean boolean20 = registrationRepository0.addRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test550");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean13 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService14 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str17 = cancelRegistrationService14.cancelRegistration("", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Invalid Student ID!" + "'", str17, "Invalid Student ID!");
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test551");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        int int9 = registrationRepository0.getTotalRegistrations();
        boolean boolean12 = registrationRepository0.removeRegistration("", "hi!");
        business.CancelRegistrationService cancelRegistrationService13 = new business.CancelRegistrationService(registrationRepository0);
        int int14 = cancelRegistrationService13.getTotalRegistrations();
        java.lang.Class<?> wildcardClass15 = cancelRegistrationService13.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test552");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = registrationRepository0.removeRegistration("hi!", "hi!");
        boolean boolean18 = registrationRepository0.isRegistered("", "hi!");
        boolean boolean21 = registrationRepository0.addRegistration("Invalid Student ID!", "");
        int int23 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean26 = registrationRepository0.addRegistration("", "Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        int int28 = registrationRepository0.getTotalRegistrations();
        int int29 = registrationRepository0.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test553");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = registrationRepository0.removeRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService16 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        java.lang.Class<?> wildcardClass18 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test554");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean12 = registrationRepository0.removeRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean15 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        int int16 = registrationRepository0.getTotalRegistrations();
        int int18 = registrationRepository0.getEventRegistrationCount("");
        boolean boolean21 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean24 = registrationRepository0.removeRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test555");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        int int10 = cancelRegistrationService9.getTotalRegistrations();
        boolean boolean12 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean16 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean18 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        int int20 = cancelRegistrationService9.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test556");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = registrationRepository0.getTotalRegistrations();
        int int7 = registrationRepository0.getEventRegistrationCount("");
        boolean boolean10 = registrationRepository0.removeRegistration("Invalid Student ID!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test557");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        boolean boolean15 = registrationRepository0.addRegistration("", "");
        int int16 = registrationRepository0.getTotalRegistrations();
        int int17 = registrationRepository0.getTotalRegistrations();
        boolean boolean20 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test558");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        int int10 = registrationRepository0.getTotalRegistrations();
        int int12 = registrationRepository0.getEventRegistrationCount("");
        boolean boolean15 = registrationRepository0.addRegistration("", "hi!");
        int int16 = registrationRepository0.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test559");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = registrationRepository0.getTotalRegistrations();
        boolean boolean8 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        int int10 = registrationRepository0.getTotalRegistrations();
        boolean boolean13 = registrationRepository0.addRegistration("Invalid Student ID!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test560");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        java.lang.String str8 = cancelRegistrationService3.cancelRegistration("Invalid Student ID!", "Invalid Student ID!");
        java.lang.String str11 = cancelRegistrationService3.cancelRegistration("Invalid Student ID!", "hi!");
        java.lang.String str14 = cancelRegistrationService3.cancelRegistration("hi!", "Invalid Student ID!");
        boolean boolean17 = cancelRegistrationService3.checkRegistration("Invalid Student ID!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Invalid Student ID!" + "'", str8, "Invalid Student ID!");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Invalid Student ID!" + "'", str11, "Invalid Student ID!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Invalid Student ID!" + "'", str14, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test561");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = cancelRegistrationService3.checkRegistration("hi!", "hi!");
        boolean boolean8 = cancelRegistrationService3.isValidStudentId("hi!");
        boolean boolean11 = cancelRegistrationService3.checkRegistration("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test562");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        int int15 = registrationRepository0.getEventRegistrationCount("hi!");
        int int17 = registrationRepository0.getEventRegistrationCount("");
        int int19 = registrationRepository0.getEventRegistrationCount("");
        int int21 = registrationRepository0.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test563");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int13 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean16 = registrationRepository0.addRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService17 = new business.CancelRegistrationService(registrationRepository0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test564");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        boolean boolean9 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test565");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService14 = new business.CancelRegistrationService(registrationRepository0);
        int int15 = registrationRepository0.getTotalRegistrations();
        int int16 = registrationRepository0.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test566");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        java.lang.String str8 = cancelRegistrationService3.cancelRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean10 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        boolean boolean12 = cancelRegistrationService3.isValidStudentId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Invalid Student ID!" + "'", str8, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test567");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.removeRegistration("Invalid Student ID!", "hi!");
        boolean boolean14 = registrationRepository0.isRegistered("", "hi!");
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test568");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        int int7 = cancelRegistrationService2.getEventRegistrationCount("");
        boolean boolean9 = cancelRegistrationService2.isValidStudentId("");
        java.lang.Class<?> wildcardClass10 = cancelRegistrationService2.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test569");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService8 = new business.CancelRegistrationService(registrationRepository0);
        int int10 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test570");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService8 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean11 = registrationRepository0.addRegistration("Invalid Student ID!", "");
        boolean boolean14 = registrationRepository0.addRegistration("", "");
        boolean boolean17 = registrationRepository0.removeRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test571");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean9 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int10 = registrationRepository0.getTotalRegistrations();
        int int11 = registrationRepository0.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test572");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        int int8 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        int int10 = cancelRegistrationService9.getTotalRegistrations();
        boolean boolean12 = cancelRegistrationService9.isValidEventId("hi!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test573");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        int int16 = cancelRegistrationService15.getTotalRegistrations();
        int int17 = cancelRegistrationService15.getTotalRegistrations();
        int int19 = cancelRegistrationService15.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test574");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        boolean boolean16 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test575");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getTotalRegistrations();
        int int9 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test576");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        boolean boolean9 = cancelRegistrationService3.isValidStudentId("");
        boolean boolean12 = cancelRegistrationService3.checkRegistration("hi!", "hi!");
        java.lang.String str15 = cancelRegistrationService3.cancelRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Invalid Student ID!" + "'", str15, "Invalid Student ID!");
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test577");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        boolean boolean3 = registrationRepository0.isRegistered("hi!", "hi!");
        int int5 = registrationRepository0.getEventRegistrationCount("hi!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        int int8 = cancelRegistrationService6.getEventRegistrationCount("");
        int int10 = cancelRegistrationService6.getEventRegistrationCount("");
        boolean boolean13 = cancelRegistrationService6.checkRegistration("", "");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test578");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        int int10 = cancelRegistrationService9.getTotalRegistrations();
        boolean boolean12 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean16 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean18 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean21 = cancelRegistrationService9.checkRegistration("Invalid Student ID!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test579");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        int int16 = cancelRegistrationService15.getTotalRegistrations();
        int int17 = cancelRegistrationService15.getTotalRegistrations();
        boolean boolean19 = cancelRegistrationService15.isValidStudentId("hi!");
        boolean boolean22 = cancelRegistrationService15.checkRegistration("", "");
        int int24 = cancelRegistrationService15.getEventRegistrationCount("");
        int int25 = cancelRegistrationService15.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test580");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        boolean boolean15 = registrationRepository0.addRegistration("", "");
        int int16 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService17 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean20 = cancelRegistrationService17.checkRegistration("Invalid Student ID!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test581");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str7 = cancelRegistrationService4.cancelRegistration("", "hi!");
        boolean boolean9 = cancelRegistrationService4.isValidStudentId("Invalid Student ID!");
        boolean boolean11 = cancelRegistrationService4.isValidEventId("");
        int int13 = cancelRegistrationService4.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test582");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService7 = new business.CancelRegistrationService(registrationRepository0);
        int int9 = registrationRepository0.getEventRegistrationCount("hi!");
        int int10 = registrationRepository0.getTotalRegistrations();
        boolean boolean13 = registrationRepository0.addRegistration("", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test583");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean10 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        int int11 = registrationRepository0.getTotalRegistrations();
        int int12 = registrationRepository0.getTotalRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService14 = new business.CancelRegistrationService(registrationRepository0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test584");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = cancelRegistrationService3.checkRegistration("hi!", "hi!");
        boolean boolean9 = cancelRegistrationService3.checkRegistration("Invalid Student ID!", "");
        boolean boolean11 = cancelRegistrationService3.isValidEventId("hi!");
        int int12 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean14 = cancelRegistrationService3.isValidEventId("");
        int int16 = cancelRegistrationService3.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test585");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService8 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean11 = registrationRepository0.addRegistration("Invalid Student ID!", "");
        boolean boolean14 = registrationRepository0.addRegistration("", "");
        registrationRepository0.displayRegistrations();
        int int16 = registrationRepository0.getTotalRegistrations();
        boolean boolean19 = registrationRepository0.addRegistration("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService20 = new business.CancelRegistrationService(registrationRepository0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test586");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int10 = registrationRepository0.getTotalRegistrations();
        boolean boolean13 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test587");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        int int16 = cancelRegistrationService15.getTotalRegistrations();
        int int17 = cancelRegistrationService15.getTotalRegistrations();
        boolean boolean19 = cancelRegistrationService15.isValidStudentId("hi!");
        boolean boolean22 = cancelRegistrationService15.checkRegistration("Invalid Student ID!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test588");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        boolean boolean7 = cancelRegistrationService2.isValidEventId("Invalid Student ID!");
        boolean boolean9 = cancelRegistrationService2.isValidStudentId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test589");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        boolean boolean7 = cancelRegistrationService2.isValidStudentId("hi!");
        java.lang.String str10 = cancelRegistrationService2.cancelRegistration("Invalid Student ID!", "");
        boolean boolean12 = cancelRegistrationService2.isValidStudentId("Invalid Student ID!");
        boolean boolean15 = cancelRegistrationService2.checkRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean17 = cancelRegistrationService2.isValidStudentId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Invalid Student ID!" + "'", str10, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test590");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        boolean boolean7 = cancelRegistrationService3.isValidStudentId("");
        int int8 = cancelRegistrationService3.getTotalRegistrations();
        java.lang.Class<?> wildcardClass9 = cancelRegistrationService3.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test591");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        int int11 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean14 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        int int16 = registrationRepository0.getEventRegistrationCount("hi!");
        int int17 = registrationRepository0.getTotalRegistrations();
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test592");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        boolean boolean9 = cancelRegistrationService3.isValidStudentId("");
        boolean boolean12 = cancelRegistrationService3.checkRegistration("hi!", "hi!");
        int int14 = cancelRegistrationService3.getEventRegistrationCount("");
        boolean boolean16 = cancelRegistrationService3.isValidEventId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test593");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getTotalRegistrations();
        boolean boolean10 = registrationRepository0.removeRegistration("", "hi!");
        int int12 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService13 = new business.CancelRegistrationService(registrationRepository0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test594");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int13 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean16 = registrationRepository0.isRegistered("hi!", "");
        java.lang.Class<?> wildcardClass17 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test595");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean18 = registrationRepository0.isRegistered("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean22 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test596");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = registrationRepository0.getTotalRegistrations();
        boolean boolean8 = registrationRepository0.addRegistration("", "hi!");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean13 = registrationRepository0.removeRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test597");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        int int16 = cancelRegistrationService15.getTotalRegistrations();
        int int17 = cancelRegistrationService15.getTotalRegistrations();
        boolean boolean19 = cancelRegistrationService15.isValidStudentId("hi!");
        boolean boolean21 = cancelRegistrationService15.isValidEventId("Invalid Student ID!");
        boolean boolean23 = cancelRegistrationService15.isValidEventId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test598");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        boolean boolean7 = cancelRegistrationService2.isValidStudentId("hi!");
        java.lang.String str10 = cancelRegistrationService2.cancelRegistration("Invalid Student ID!", "");
        boolean boolean12 = cancelRegistrationService2.isValidStudentId("Invalid Student ID!");
        boolean boolean15 = cancelRegistrationService2.checkRegistration("", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Invalid Student ID!" + "'", str10, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test599");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        int int7 = registrationRepository0.getEventRegistrationCount("");
        int int9 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean14 = registrationRepository0.addRegistration("Invalid Student ID!", "Invalid Student ID!");
        java.lang.Class<?> wildcardClass15 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test600");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        int int7 = registrationRepository0.getEventRegistrationCount("");
        int int9 = registrationRepository0.getEventRegistrationCount("hi!");
        int int10 = registrationRepository0.getTotalRegistrations();
        int int11 = registrationRepository0.getTotalRegistrations();
        int int12 = registrationRepository0.getTotalRegistrations();
        boolean boolean15 = registrationRepository0.removeRegistration("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 1 + "'", int11 == 1);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 1 + "'", int12 == 1);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test601");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        boolean boolean15 = registrationRepository0.addRegistration("", "");
        int int16 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService17 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean19 = cancelRegistrationService17.isValidEventId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test602");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        int int14 = registrationRepository0.getEventRegistrationCount("");
        int int16 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean19 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean22 = registrationRepository0.isRegistered("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test603");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        boolean boolean8 = cancelRegistrationService2.checkRegistration("Invalid Student ID!", "hi!");
        int int9 = cancelRegistrationService2.getTotalRegistrations();
        int int11 = cancelRegistrationService2.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test604");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        java.lang.Class<?> wildcardClass8 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test605");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean9 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean12 = registrationRepository0.addRegistration("", "");
        int int14 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test606");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = cancelRegistrationService4.getTotalRegistrations();
        java.lang.String str8 = cancelRegistrationService4.cancelRegistration("", "hi!");
        java.lang.String str11 = cancelRegistrationService4.cancelRegistration("", "hi!");
        boolean boolean14 = cancelRegistrationService4.checkRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Invalid Student ID!" + "'", str8, "Invalid Student ID!");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Invalid Student ID!" + "'", str11, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test607");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.addRegistration("", "hi!");
        boolean boolean9 = registrationRepository0.addRegistration("", "hi!");
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test608");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService8 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean10 = cancelRegistrationService8.isValidStudentId("");
        java.lang.String str13 = cancelRegistrationService8.cancelRegistration("hi!", "hi!");
        java.lang.String str16 = cancelRegistrationService8.cancelRegistration("", "hi!");
        boolean boolean18 = cancelRegistrationService8.isValidStudentId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Invalid Student ID!" + "'", str13, "Invalid Student ID!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Invalid Student ID!" + "'", str16, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test609");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int12 = registrationRepository0.getTotalRegistrations();
        int int14 = registrationRepository0.getEventRegistrationCount("");
        boolean boolean17 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService18 = new business.CancelRegistrationService(registrationRepository0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test610");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        int int8 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean11 = cancelRegistrationService9.isValidStudentId("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService9.checkRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean16 = cancelRegistrationService9.isValidStudentId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test611");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test612");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        int int11 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean14 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        int int16 = registrationRepository0.getEventRegistrationCount("hi!");
        int int17 = registrationRepository0.getTotalRegistrations();
        boolean boolean20 = registrationRepository0.addRegistration("", "");
        boolean boolean23 = registrationRepository0.removeRegistration("Invalid Student ID!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test613");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        int int16 = cancelRegistrationService15.getTotalRegistrations();
        int int17 = cancelRegistrationService15.getTotalRegistrations();
        boolean boolean19 = cancelRegistrationService15.isValidStudentId("hi!");
        boolean boolean22 = cancelRegistrationService15.checkRegistration("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test614");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean13 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService14 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean16 = cancelRegistrationService14.isValidStudentId("hi!");
        boolean boolean18 = cancelRegistrationService14.isValidEventId("hi!");
        int int20 = cancelRegistrationService14.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean23 = cancelRegistrationService14.checkRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test615");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str14 = cancelRegistrationService11.cancelRegistration("", "");
        boolean boolean16 = cancelRegistrationService11.isValidEventId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Invalid Student ID!" + "'", str14, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test616");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService14 = new business.CancelRegistrationService(registrationRepository0);
        int int16 = cancelRegistrationService14.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test617");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        int int7 = registrationRepository0.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test618");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean18 = registrationRepository0.isRegistered("Invalid Student ID!", "");
        int int19 = registrationRepository0.getTotalRegistrations();
        boolean boolean22 = registrationRepository0.removeRegistration("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test619");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = registrationRepository0.removeRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService16 = new business.CancelRegistrationService(registrationRepository0);
        int int18 = cancelRegistrationService16.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean20 = cancelRegistrationService16.isValidEventId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test620");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        boolean boolean3 = registrationRepository0.isRegistered("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = registrationRepository0.getTotalRegistrations();
        boolean boolean8 = registrationRepository0.addRegistration("", "");
        boolean boolean11 = registrationRepository0.addRegistration("", "hi!");
        java.lang.Class<?> wildcardClass12 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test621");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        int int8 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean11 = registrationRepository0.addRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test622");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str7 = cancelRegistrationService4.cancelRegistration("", "hi!");
        boolean boolean9 = cancelRegistrationService4.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService4.isValidEventId("");
        java.lang.String str14 = cancelRegistrationService4.cancelRegistration("", "hi!");
        int int16 = cancelRegistrationService4.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Invalid Student ID!" + "'", str14, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test623");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService8 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean10 = cancelRegistrationService8.isValidStudentId("");
        java.lang.String str13 = cancelRegistrationService8.cancelRegistration("hi!", "hi!");
        java.lang.String str16 = cancelRegistrationService8.cancelRegistration("", "hi!");
        int int18 = cancelRegistrationService8.getEventRegistrationCount("Invalid Student ID!");
        java.lang.String str21 = cancelRegistrationService8.cancelRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Invalid Student ID!" + "'", str13, "Invalid Student ID!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Invalid Student ID!" + "'", str16, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Invalid Student ID!" + "'", str21, "Invalid Student ID!");
    }

    @Test
    public void test624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test624");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean12 = registrationRepository0.isRegistered("", "");
        business.CancelRegistrationService cancelRegistrationService13 = new business.CancelRegistrationService(registrationRepository0);
        int int14 = cancelRegistrationService13.getTotalRegistrations();
        int int16 = cancelRegistrationService13.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test625");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        int int16 = cancelRegistrationService15.getTotalRegistrations();
        int int17 = cancelRegistrationService15.getTotalRegistrations();
        boolean boolean19 = cancelRegistrationService15.isValidStudentId("hi!");
        int int21 = cancelRegistrationService15.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test626");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        boolean boolean3 = registrationRepository0.isRegistered("hi!", "hi!");
        int int5 = registrationRepository0.getEventRegistrationCount("hi!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean9 = registrationRepository0.isRegistered("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test627");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        int int9 = cancelRegistrationService3.getEventRegistrationCount("");
        boolean boolean11 = cancelRegistrationService3.isValidEventId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test628");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        int int8 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        int int11 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        int int14 = registrationRepository0.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
    }

    @Test
    public void test629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test629");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        int int7 = cancelRegistrationService2.getEventRegistrationCount("");
        boolean boolean10 = cancelRegistrationService2.checkRegistration("hi!", "Invalid Student ID!");
        boolean boolean12 = cancelRegistrationService2.isValidEventId("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService2.isValidEventId("");
        boolean boolean17 = cancelRegistrationService2.checkRegistration("Invalid Student ID!", "");
        boolean boolean19 = cancelRegistrationService2.isValidEventId("hi!");
        boolean boolean21 = cancelRegistrationService2.isValidEventId("hi!");
        boolean boolean23 = cancelRegistrationService2.isValidEventId("hi!");
        boolean boolean25 = cancelRegistrationService2.isValidStudentId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test630");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        boolean boolean9 = cancelRegistrationService3.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService3.isValidEventId("");
        boolean boolean13 = cancelRegistrationService3.isValidStudentId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test631");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        boolean boolean8 = cancelRegistrationService3.checkRegistration("hi!", "");
        boolean boolean11 = cancelRegistrationService3.checkRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test632");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        boolean boolean7 = cancelRegistrationService2.isValidStudentId("hi!");
        int int8 = cancelRegistrationService2.getTotalRegistrations();
        boolean boolean11 = cancelRegistrationService2.checkRegistration("hi!", "hi!");
        boolean boolean13 = cancelRegistrationService2.isValidStudentId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test633");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean4 = cancelRegistrationService2.isValidStudentId("");
        boolean boolean7 = cancelRegistrationService2.checkRegistration("", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test634");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = registrationRepository0.getTotalRegistrations();
        int int7 = registrationRepository0.getEventRegistrationCount("");
        int int8 = registrationRepository0.getTotalRegistrations();
        boolean boolean11 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test635");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean4 = cancelRegistrationService2.isValidStudentId("");
        boolean boolean7 = cancelRegistrationService2.checkRegistration("hi!", "hi!");
        boolean boolean9 = cancelRegistrationService2.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService2.isValidEventId("");
        int int12 = cancelRegistrationService2.getTotalRegistrations();
        int int13 = cancelRegistrationService2.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test636");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        boolean boolean3 = registrationRepository0.isRegistered("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = registrationRepository0.getTotalRegistrations();
        int int7 = registrationRepository0.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test637");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean11 = registrationRepository0.isRegistered("Invalid Student ID!", "");
        boolean boolean14 = registrationRepository0.isRegistered("", "");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean18 = registrationRepository0.addRegistration("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test638");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean4 = cancelRegistrationService2.isValidStudentId("");
        boolean boolean7 = cancelRegistrationService2.checkRegistration("hi!", "hi!");
        boolean boolean9 = cancelRegistrationService2.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService2.isValidEventId("");
        int int12 = cancelRegistrationService2.getTotalRegistrations();
        boolean boolean15 = cancelRegistrationService2.checkRegistration("", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test639");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        boolean boolean15 = registrationRepository0.addRegistration("", "");
        int int16 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService17 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean20 = registrationRepository0.isRegistered("", "hi!");
        boolean boolean23 = registrationRepository0.addRegistration("", "");
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test640");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        int int10 = cancelRegistrationService9.getTotalRegistrations();
        boolean boolean12 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean16 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean19 = cancelRegistrationService9.checkRegistration("", "");
        int int21 = cancelRegistrationService9.getEventRegistrationCount("hi!");
        int int22 = cancelRegistrationService9.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
    }

    @Test
    public void test641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test641");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        int int7 = cancelRegistrationService2.getEventRegistrationCount("");
        boolean boolean9 = cancelRegistrationService2.isValidStudentId("hi!");
        int int11 = cancelRegistrationService2.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test642");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        boolean boolean7 = cancelRegistrationService2.isValidStudentId("hi!");
        int int9 = cancelRegistrationService2.getEventRegistrationCount("hi!");
        boolean boolean11 = cancelRegistrationService2.isValidEventId("");
        boolean boolean14 = cancelRegistrationService2.checkRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test643");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService8 = new business.CancelRegistrationService(registrationRepository0);
        int int9 = cancelRegistrationService8.getTotalRegistrations();
        boolean boolean11 = cancelRegistrationService8.isValidEventId("");
        boolean boolean13 = cancelRegistrationService8.isValidEventId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test644");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean10 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        int int12 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        int int14 = registrationRepository0.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test645");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int6 = cancelRegistrationService3.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test646");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService8 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean10 = cancelRegistrationService8.isValidStudentId("hi!");
        java.lang.String str13 = cancelRegistrationService8.cancelRegistration("Invalid Student ID!", "");
        java.lang.String str16 = cancelRegistrationService8.cancelRegistration("hi!", "Invalid Student ID!");
        int int17 = cancelRegistrationService8.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Invalid Student ID!" + "'", str13, "Invalid Student ID!");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Invalid Student ID!" + "'", str16, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test647");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int13 = registrationRepository0.getEventRegistrationCount("hi!");
        int int15 = registrationRepository0.getEventRegistrationCount("");
        java.lang.Class<?> wildcardClass16 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test648");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        boolean boolean8 = cancelRegistrationService2.checkRegistration("Invalid Student ID!", "hi!");
        int int9 = cancelRegistrationService2.getTotalRegistrations();
        boolean boolean11 = cancelRegistrationService2.isValidStudentId("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService2.checkRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test649");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        boolean boolean15 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        boolean boolean18 = registrationRepository0.addRegistration("", "Invalid Student ID!");
        int int20 = registrationRepository0.getEventRegistrationCount("");
        boolean boolean23 = registrationRepository0.isRegistered("hi!", "");
        int int25 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean28 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        java.lang.Class<?> wildcardClass29 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(wildcardClass29);
    }

    @Test
    public void test650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test650");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        int int9 = cancelRegistrationService3.getEventRegistrationCount("");
        int int10 = cancelRegistrationService3.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test651");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        boolean boolean9 = cancelRegistrationService3.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        boolean boolean13 = cancelRegistrationService3.isValidStudentId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test652");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        int int11 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean14 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        int int16 = registrationRepository0.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test653");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean12 = cancelRegistrationService10.isValidEventId("hi!");
        boolean boolean14 = cancelRegistrationService10.isValidStudentId("");
        boolean boolean16 = cancelRegistrationService10.isValidEventId("");
        boolean boolean18 = cancelRegistrationService10.isValidStudentId("Invalid Student ID!");
        java.lang.String str21 = cancelRegistrationService10.cancelRegistration("", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Invalid Student ID!" + "'", str21, "Invalid Student ID!");
    }

    @Test
    public void test654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test654");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        java.lang.String str8 = cancelRegistrationService3.cancelRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean10 = cancelRegistrationService3.isValidStudentId("");
        int int12 = cancelRegistrationService3.getEventRegistrationCount("hi!");
        boolean boolean14 = cancelRegistrationService3.isValidStudentId("hi!");
        boolean boolean17 = cancelRegistrationService3.checkRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Invalid Student ID!" + "'", str8, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test655");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        boolean boolean9 = cancelRegistrationService3.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService3.isValidStudentId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test656");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        int int7 = cancelRegistrationService2.getEventRegistrationCount("");
        boolean boolean10 = cancelRegistrationService2.checkRegistration("hi!", "Invalid Student ID!");
        boolean boolean12 = cancelRegistrationService2.isValidEventId("Invalid Student ID!");
        int int14 = cancelRegistrationService2.getEventRegistrationCount("hi!");
        boolean boolean16 = cancelRegistrationService2.isValidEventId("Invalid Student ID!");
        boolean boolean18 = cancelRegistrationService2.isValidStudentId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test657");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        registrationRepository0.displayRegistrations();
        int int3 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = cancelRegistrationService4.isValidStudentId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test658");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        int int11 = cancelRegistrationService10.getTotalRegistrations();
        boolean boolean13 = cancelRegistrationService10.isValidEventId("Invalid Student ID!");
        boolean boolean16 = cancelRegistrationService10.checkRegistration("", "Invalid Student ID!");
        boolean boolean19 = cancelRegistrationService10.checkRegistration("Invalid Student ID!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test659");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = registrationRepository0.getTotalRegistrations();
        boolean boolean8 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean11 = registrationRepository0.removeRegistration("hi!", "Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test660");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        int int10 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        int int12 = registrationRepository0.getEventRegistrationCount("");
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test661");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test662");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        int int14 = registrationRepository0.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test663");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        boolean boolean3 = registrationRepository0.isRegistered("hi!", "hi!");
        int int5 = registrationRepository0.getEventRegistrationCount("hi!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        int int8 = cancelRegistrationService6.getEventRegistrationCount("");
        int int10 = cancelRegistrationService6.getEventRegistrationCount("");
        boolean boolean13 = cancelRegistrationService6.checkRegistration("", "hi!");
        int int15 = cancelRegistrationService6.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test664");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int12 = cancelRegistrationService11.getTotalRegistrations();
        boolean boolean14 = cancelRegistrationService11.isValidEventId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test665");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        boolean boolean8 = cancelRegistrationService2.checkRegistration("Invalid Student ID!", "hi!");
        int int9 = cancelRegistrationService2.getTotalRegistrations();
        boolean boolean11 = cancelRegistrationService2.isValidStudentId("Invalid Student ID!");
        boolean boolean13 = cancelRegistrationService2.isValidEventId("hi!");
        boolean boolean15 = cancelRegistrationService2.isValidStudentId("hi!");
        boolean boolean18 = cancelRegistrationService2.checkRegistration("hi!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test666");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        java.lang.Class<?> wildcardClass14 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test667");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        int int9 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean13 = registrationRepository0.isRegistered("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService14 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean17 = cancelRegistrationService14.checkRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test668");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean4 = cancelRegistrationService2.isValidStudentId("");
        boolean boolean7 = cancelRegistrationService2.checkRegistration("hi!", "hi!");
        boolean boolean9 = cancelRegistrationService2.isValidStudentId("");
        boolean boolean12 = cancelRegistrationService2.checkRegistration("Invalid Student ID!", "hi!");
        java.lang.String str15 = cancelRegistrationService2.cancelRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean17 = cancelRegistrationService2.isValidEventId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Invalid Student ID!" + "'", str15, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test669");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean13 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean16 = registrationRepository0.removeRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean19 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test670");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        boolean boolean9 = cancelRegistrationService3.isValidStudentId("");
        boolean boolean12 = cancelRegistrationService3.checkRegistration("hi!", "hi!");
        java.lang.String str15 = cancelRegistrationService3.cancelRegistration("Invalid Student ID!", "hi!");
        boolean boolean18 = cancelRegistrationService3.checkRegistration("hi!", "");
        boolean boolean20 = cancelRegistrationService3.isValidStudentId("Invalid Student ID!");
        int int22 = cancelRegistrationService3.getEventRegistrationCount("hi!");
        boolean boolean24 = cancelRegistrationService3.isValidStudentId("hi!");
        int int26 = cancelRegistrationService3.getEventRegistrationCount("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Invalid Student ID!" + "'", str15, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
    }

    @Test
    public void test671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test671");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int16 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test672");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService2.getEventRegistrationCount("Invalid Student ID!");
        java.lang.String str7 = cancelRegistrationService2.cancelRegistration("Invalid Student ID!", "");
        boolean boolean10 = cancelRegistrationService2.checkRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test673");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        boolean boolean3 = registrationRepository0.isRegistered("hi!", "hi!");
        int int5 = registrationRepository0.getEventRegistrationCount("hi!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean9 = registrationRepository0.isRegistered("hi!", "");
        java.lang.Class<?> wildcardClass10 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test674");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str7 = cancelRegistrationService4.cancelRegistration("", "hi!");
        boolean boolean9 = cancelRegistrationService4.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService4.isValidEventId("");
        java.lang.String str14 = cancelRegistrationService4.cancelRegistration("", "hi!");
        boolean boolean17 = cancelRegistrationService4.checkRegistration("", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Invalid Student ID!" + "'", str14, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test675");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int12 = registrationRepository0.getTotalRegistrations();
        int int14 = registrationRepository0.getEventRegistrationCount("");
        boolean boolean17 = registrationRepository0.isRegistered("hi!", "");
        int int18 = registrationRepository0.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test676");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test677");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean9 = cancelRegistrationService6.checkRegistration("", "");
        int int11 = cancelRegistrationService6.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService6.checkRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test678");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        int int12 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService13 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test679");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        java.lang.String str8 = cancelRegistrationService3.cancelRegistration("Invalid Student ID!", "Invalid Student ID!");
        java.lang.String str11 = cancelRegistrationService3.cancelRegistration("Invalid Student ID!", "hi!");
        java.lang.String str14 = cancelRegistrationService3.cancelRegistration("hi!", "Invalid Student ID!");
        int int15 = cancelRegistrationService3.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Invalid Student ID!" + "'", str8, "Invalid Student ID!");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "Invalid Student ID!" + "'", str11, "Invalid Student ID!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Invalid Student ID!" + "'", str14, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test680");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        int int15 = registrationRepository0.getEventRegistrationCount("hi!");
        int int17 = registrationRepository0.getEventRegistrationCount("");
        int int18 = registrationRepository0.getTotalRegistrations();
        boolean boolean21 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test681");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.removeRegistration("Invalid Student ID!", "hi!");
        int int15 = registrationRepository0.getTotalRegistrations();
        boolean boolean18 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean21 = registrationRepository0.addRegistration("", "");
        int int22 = registrationRepository0.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
    }

    @Test
    public void test682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test682");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        int int9 = registrationRepository0.getTotalRegistrations();
        boolean boolean12 = registrationRepository0.removeRegistration("", "hi!");
        business.CancelRegistrationService cancelRegistrationService13 = new business.CancelRegistrationService(registrationRepository0);
        int int14 = cancelRegistrationService13.getTotalRegistrations();
        int int15 = cancelRegistrationService13.getTotalRegistrations();
        boolean boolean18 = cancelRegistrationService13.checkRegistration("", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test683");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = cancelRegistrationService4.getTotalRegistrations();
        java.lang.String str8 = cancelRegistrationService4.cancelRegistration("", "hi!");
        int int9 = cancelRegistrationService4.getTotalRegistrations();
        boolean boolean11 = cancelRegistrationService4.isValidEventId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Invalid Student ID!" + "'", str8, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test684");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = registrationRepository0.removeRegistration("hi!", "hi!");
        boolean boolean18 = registrationRepository0.isRegistered("", "hi!");
        boolean boolean21 = registrationRepository0.addRegistration("Invalid Student ID!", "");
        int int23 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean26 = registrationRepository0.addRegistration("", "Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test685");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean5 = registrationRepository0.addRegistration("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService6 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean9 = cancelRegistrationService6.checkRegistration("", "Invalid Student ID!");
        boolean boolean11 = cancelRegistrationService6.isValidStudentId("hi!");
        boolean boolean13 = cancelRegistrationService6.isValidStudentId("hi!");
        int int14 = cancelRegistrationService6.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 1 + "'", int14 == 1);
    }

    @Test
    public void test686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test686");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService14 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        boolean boolean18 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        boolean boolean21 = registrationRepository0.isRegistered("hi!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test687");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        int int9 = cancelRegistrationService3.getEventRegistrationCount("hi!");
        int int11 = cancelRegistrationService3.getEventRegistrationCount("");
        int int12 = cancelRegistrationService3.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test688");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        boolean boolean3 = registrationRepository0.isRegistered("hi!", "hi!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = registrationRepository0.getTotalRegistrations();
        boolean boolean8 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test689");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int13 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean16 = registrationRepository0.isRegistered("hi!", "");
        boolean boolean19 = registrationRepository0.addRegistration("hi!", "hi!");
        java.lang.Class<?> wildcardClass20 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test690");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean10 = registrationRepository0.addRegistration("", "hi!");
        boolean boolean13 = registrationRepository0.addRegistration("Invalid Student ID!", "hi!");
        boolean boolean16 = registrationRepository0.addRegistration("Invalid Student ID!", "hi!");
        boolean boolean19 = registrationRepository0.addRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test691");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = cancelRegistrationService3.checkRegistration("hi!", "Invalid Student ID!");
        boolean boolean8 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        boolean boolean11 = cancelRegistrationService3.checkRegistration("hi!", "");
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test692");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str7 = cancelRegistrationService4.cancelRegistration("", "hi!");
        int int9 = cancelRegistrationService4.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean11 = cancelRegistrationService4.isValidStudentId("hi!");
        boolean boolean13 = cancelRegistrationService4.isValidStudentId("hi!");
        boolean boolean16 = cancelRegistrationService4.checkRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test693");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str7 = cancelRegistrationService4.cancelRegistration("", "hi!");
        boolean boolean9 = cancelRegistrationService4.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService4.isValidStudentId("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService4.checkRegistration("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Invalid Student ID!" + "'", str7, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test694");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        boolean boolean8 = registrationRepository0.addRegistration("hi!", "Invalid Student ID!");
        int int9 = registrationRepository0.getTotalRegistrations();
        boolean boolean12 = registrationRepository0.addRegistration("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService13 = new business.CancelRegistrationService(registrationRepository0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 1 + "'", int9 == 1);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test695");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int2 = registrationRepository0.getEventRegistrationCount("hi!");
        int int3 = registrationRepository0.getTotalRegistrations();
        boolean boolean6 = registrationRepository0.addRegistration("", "hi!");
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test696");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        int int8 = registrationRepository0.getTotalRegistrations();
        registrationRepository0.displayRegistrations();
        boolean boolean12 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean15 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test697");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean4 = cancelRegistrationService2.isValidStudentId("");
        boolean boolean7 = cancelRegistrationService2.checkRegistration("hi!", "hi!");
        boolean boolean9 = cancelRegistrationService2.isValidStudentId("");
        boolean boolean11 = cancelRegistrationService2.isValidEventId("");
        int int12 = cancelRegistrationService2.getTotalRegistrations();
        boolean boolean14 = cancelRegistrationService2.isValidStudentId("");
        int int15 = cancelRegistrationService2.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test698");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int13 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean16 = registrationRepository0.isRegistered("hi!", "");
        boolean boolean19 = registrationRepository0.removeRegistration("hi!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test699");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        java.lang.String str8 = cancelRegistrationService3.cancelRegistration("Invalid Student ID!", "hi!");
        int int9 = cancelRegistrationService3.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "Invalid Student ID!" + "'", str8, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test700");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService8 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean11 = cancelRegistrationService8.checkRegistration("", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test701");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        boolean boolean15 = registrationRepository0.addRegistration("", "");
        int int16 = registrationRepository0.getTotalRegistrations();
        int int17 = registrationRepository0.getTotalRegistrations();
        boolean boolean20 = registrationRepository0.isRegistered("hi!", "hi!");
        boolean boolean23 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test702");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        boolean boolean8 = cancelRegistrationService2.checkRegistration("Invalid Student ID!", "hi!");
        int int9 = cancelRegistrationService2.getTotalRegistrations();
        boolean boolean11 = cancelRegistrationService2.isValidStudentId("Invalid Student ID!");
        boolean boolean13 = cancelRegistrationService2.isValidEventId("hi!");
        java.lang.String str16 = cancelRegistrationService2.cancelRegistration("", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Invalid Student ID!" + "'", str16, "Invalid Student ID!");
    }

    @Test
    public void test703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test703");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        int int7 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        int int8 = registrationRepository0.getTotalRegistrations();
        boolean boolean11 = registrationRepository0.removeRegistration("hi!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test704");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = registrationRepository0.getTotalRegistrations();
        int int7 = registrationRepository0.getEventRegistrationCount("");
        int int8 = registrationRepository0.getTotalRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test705");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean14 = cancelRegistrationService12.isValidEventId("");
        boolean boolean16 = cancelRegistrationService12.isValidEventId("");
        int int18 = cancelRegistrationService12.getEventRegistrationCount("hi!");
        int int20 = cancelRegistrationService12.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test706");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        registrationRepository0.displayRegistrations();
        java.lang.Class<?> wildcardClass3 = registrationRepository0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test707");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        boolean boolean3 = registrationRepository0.isRegistered("hi!", "hi!");
        int int5 = registrationRepository0.getEventRegistrationCount("");
        boolean boolean8 = registrationRepository0.isRegistered("hi!", "hi!");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test708");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService8 = new business.CancelRegistrationService(registrationRepository0);
        int int10 = cancelRegistrationService8.getEventRegistrationCount("");
        int int11 = cancelRegistrationService8.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test709");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService2.getEventRegistrationCount("Invalid Student ID!");
        int int5 = cancelRegistrationService2.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService2.isValidEventId("");
        java.lang.String str10 = cancelRegistrationService2.cancelRegistration("", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Invalid Student ID!" + "'", str10, "Invalid Student ID!");
    }

    @Test
    public void test710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test710");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService12 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean14 = cancelRegistrationService12.isValidEventId("");
        boolean boolean16 = cancelRegistrationService12.isValidEventId("");
        int int17 = cancelRegistrationService12.getTotalRegistrations();
        boolean boolean19 = cancelRegistrationService12.isValidEventId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test711");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.removeRegistration("Invalid Student ID!", "hi!");
        int int15 = registrationRepository0.getTotalRegistrations();
        boolean boolean18 = registrationRepository0.isRegistered("Invalid Student ID!", "Invalid Student ID!");
        int int19 = registrationRepository0.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test712");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        int int11 = cancelRegistrationService10.getTotalRegistrations();
        java.lang.String str14 = cancelRegistrationService10.cancelRegistration("hi!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "Invalid Student ID!" + "'", str14, "Invalid Student ID!");
    }

    @Test
    public void test713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test713");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        int int7 = cancelRegistrationService2.getEventRegistrationCount("");
        boolean boolean10 = cancelRegistrationService2.checkRegistration("hi!", "Invalid Student ID!");
        boolean boolean12 = cancelRegistrationService2.isValidEventId("Invalid Student ID!");
        int int14 = cancelRegistrationService2.getEventRegistrationCount("hi!");
        int int16 = cancelRegistrationService2.getEventRegistrationCount("Invalid Student ID!");
        java.lang.Class<?> wildcardClass17 = cancelRegistrationService2.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test714");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        registrationRepository0.displayRegistrations();
        int int3 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        int int5 = registrationRepository0.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test715");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        int int11 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean14 = registrationRepository0.isRegistered("", "Invalid Student ID!");
        int int16 = registrationRepository0.getEventRegistrationCount("hi!");
        int int17 = registrationRepository0.getTotalRegistrations();
        boolean boolean20 = registrationRepository0.addRegistration("", "");
        int int22 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
    }

    @Test
    public void test716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test716");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        int int7 = registrationRepository0.getEventRegistrationCount("hi!");
        registrationRepository0.displayRegistrations();
        boolean boolean11 = registrationRepository0.addRegistration("", "");
        boolean boolean14 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService15 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean18 = registrationRepository0.isRegistered("Invalid Student ID!", "");
        int int19 = registrationRepository0.getTotalRegistrations();
        int int21 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test717");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService3.getTotalRegistrations();
        int int5 = cancelRegistrationService3.getTotalRegistrations();
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        boolean boolean9 = cancelRegistrationService3.isValidStudentId("");
        boolean boolean12 = cancelRegistrationService3.checkRegistration("hi!", "hi!");
        int int14 = cancelRegistrationService3.getEventRegistrationCount("");
        int int15 = cancelRegistrationService3.getTotalRegistrations();
        int int17 = cancelRegistrationService3.getEventRegistrationCount("hi!");
        boolean boolean20 = cancelRegistrationService3.checkRegistration("hi!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test718");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        int int8 = registrationRepository0.getEventRegistrationCount("");
        business.CancelRegistrationService cancelRegistrationService9 = new business.CancelRegistrationService(registrationRepository0);
        int int10 = cancelRegistrationService9.getTotalRegistrations();
        boolean boolean12 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        boolean boolean16 = cancelRegistrationService9.isValidEventId("Invalid Student ID!");
        java.lang.String str19 = cancelRegistrationService9.cancelRegistration("", "");
        boolean boolean21 = cancelRegistrationService9.isValidEventId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "Invalid Student ID!" + "'", str19, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test719");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService14 = new business.CancelRegistrationService(registrationRepository0);
        int int16 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        boolean boolean20 = registrationRepository0.isRegistered("hi!", "hi!");
        boolean boolean23 = registrationRepository0.addRegistration("hi!", "Invalid Student ID!");
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test720");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        registrationRepository0.displayRegistrations();
        boolean boolean12 = registrationRepository0.removeRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean15 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        boolean boolean18 = registrationRepository0.removeRegistration("", "");
        business.CancelRegistrationService cancelRegistrationService19 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.Class<?> wildcardClass20 = cancelRegistrationService19.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test721");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean8 = registrationRepository0.removeRegistration("Invalid Student ID!", "");
        int int9 = registrationRepository0.getTotalRegistrations();
        boolean boolean12 = registrationRepository0.removeRegistration("", "hi!");
        business.CancelRegistrationService cancelRegistrationService13 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean15 = cancelRegistrationService13.isValidEventId("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test722");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService10 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean13 = cancelRegistrationService10.checkRegistration("Invalid Student ID!", "");
        java.lang.String str16 = cancelRegistrationService10.cancelRegistration("Invalid Student ID!", "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "Invalid Student ID!" + "'", str16, "Invalid Student ID!");
    }

    @Test
    public void test723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test723");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean6 = registrationRepository0.removeRegistration("", "");
        boolean boolean9 = registrationRepository0.isRegistered("hi!", "Invalid Student ID!");
        boolean boolean12 = registrationRepository0.addRegistration("hi!", "");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test724");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        registrationRepository0.displayRegistrations();
        boolean boolean8 = registrationRepository0.removeRegistration("", "");
        boolean boolean11 = registrationRepository0.isRegistered("", "hi!");
        registrationRepository0.displayRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test725");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str5 = cancelRegistrationService2.cancelRegistration("hi!", "hi!");
        int int7 = cancelRegistrationService2.getEventRegistrationCount("");
        boolean boolean10 = cancelRegistrationService2.checkRegistration("hi!", "Invalid Student ID!");
        boolean boolean12 = cancelRegistrationService2.isValidEventId("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService2.isValidEventId("");
        java.lang.String str17 = cancelRegistrationService2.cancelRegistration("", "");
        int int18 = cancelRegistrationService2.getTotalRegistrations();
        int int19 = cancelRegistrationService2.getTotalRegistrations();
        java.lang.Class<?> wildcardClass20 = cancelRegistrationService2.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "Invalid Student ID!" + "'", str5, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "Invalid Student ID!" + "'", str17, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test726");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int12 = cancelRegistrationService11.getTotalRegistrations();
        boolean boolean14 = cancelRegistrationService11.isValidStudentId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test727");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        boolean boolean7 = cancelRegistrationService3.isValidEventId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test728");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        boolean boolean15 = registrationRepository0.addRegistration("", "");
        int int16 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService17 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean20 = registrationRepository0.isRegistered("", "hi!");
        boolean boolean23 = registrationRepository0.addRegistration("", "");
        boolean boolean26 = registrationRepository0.removeRegistration("", "hi!");
        int int28 = registrationRepository0.getEventRegistrationCount("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
    }

    @Test
    public void test729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test729");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        registrationRepository0.displayRegistrations();
        business.CancelRegistrationService cancelRegistrationService11 = new business.CancelRegistrationService(registrationRepository0);
        int int13 = registrationRepository0.getEventRegistrationCount("hi!");
        boolean boolean16 = registrationRepository0.addRegistration("Invalid Student ID!", "hi!");
        business.CancelRegistrationService cancelRegistrationService17 = new business.CancelRegistrationService(registrationRepository0);
        java.lang.String str20 = cancelRegistrationService17.cancelRegistration("hi!", "");
        int int21 = cancelRegistrationService17.getTotalRegistrations();
        int int22 = cancelRegistrationService17.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "Invalid Student ID!" + "'", str20, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 1 + "'", int21 == 1);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 1 + "'", int22 == 1);
    }

    @Test
    public void test730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test730");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        int int4 = cancelRegistrationService2.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = cancelRegistrationService2.isValidEventId("");
        boolean boolean8 = cancelRegistrationService2.isValidStudentId("");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test731");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        business.CancelRegistrationService cancelRegistrationService4 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean7 = registrationRepository0.addRegistration("hi!", "");
        business.CancelRegistrationService cancelRegistrationService8 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean10 = cancelRegistrationService8.isValidStudentId("hi!");
        java.lang.String str13 = cancelRegistrationService8.cancelRegistration("Invalid Student ID!", "");
        int int14 = cancelRegistrationService8.getTotalRegistrations();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "Invalid Student ID!" + "'", str13, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test732");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        business.CancelRegistrationService cancelRegistrationService3 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean5 = cancelRegistrationService3.isValidEventId("Invalid Student ID!");
        boolean boolean7 = cancelRegistrationService3.isValidStudentId("");
        int int9 = cancelRegistrationService3.getEventRegistrationCount("");
        boolean boolean11 = cancelRegistrationService3.isValidStudentId("");
        int int13 = cancelRegistrationService3.getEventRegistrationCount("Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test733");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        int int3 = registrationRepository0.getEventRegistrationCount("Invalid Student ID!");
        boolean boolean6 = registrationRepository0.removeRegistration("", "Invalid Student ID!");
        boolean boolean9 = registrationRepository0.addRegistration("hi!", "");
        boolean boolean12 = registrationRepository0.isRegistered("hi!", "hi!");
        registrationRepository0.displayRegistrations();
        int int15 = registrationRepository0.getEventRegistrationCount("hi!");
        int int17 = registrationRepository0.getEventRegistrationCount("");
        int int18 = registrationRepository0.getTotalRegistrations();
        boolean boolean21 = registrationRepository0.addRegistration("Invalid Student ID!", "Invalid Student ID!");
        boolean boolean24 = registrationRepository0.addRegistration("Invalid Student ID!", "hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test734");
        data.RegistrationRepository registrationRepository0 = new data.RegistrationRepository();
        int int1 = registrationRepository0.getTotalRegistrations();
        business.CancelRegistrationService cancelRegistrationService2 = new business.CancelRegistrationService(registrationRepository0);
        boolean boolean4 = cancelRegistrationService2.isValidEventId("Invalid Student ID!");
        boolean boolean7 = cancelRegistrationService2.checkRegistration("Invalid Student ID!", "");
        java.lang.String str10 = cancelRegistrationService2.cancelRegistration("", "hi!");
        boolean boolean12 = cancelRegistrationService2.isValidEventId("Invalid Student ID!");
        boolean boolean14 = cancelRegistrationService2.isValidStudentId("hi!");
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "Invalid Student ID!" + "'", str10, "Invalid Student ID!");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }
}

