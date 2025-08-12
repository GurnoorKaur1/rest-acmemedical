/********************************************************************************************************
 * File:  TestACMEMedicalSystem.java
 * Course Materials CST 8277
 * Teddy Yap
 * (Original Author) Mike Norman
 *
 */
package acmemedical;

import static acmemedical.utility.MyConstants.APPLICATION_API_VERSION;
import static acmemedical.utility.MyConstants.APPLICATION_CONTEXT_ROOT;
import static acmemedical.utility.MyConstants.DEFAULT_ADMIN_USER;
import static acmemedical.utility.MyConstants.DEFAULT_ADMIN_USER_PASSWORD;
import static acmemedical.utility.MyConstants.DEFAULT_USER;
import static acmemedical.utility.MyConstants.DEFAULT_USER_PASSWORD;
import static acmemedical.utility.MyConstants.PHYSICIAN_RESOURCE_NAME;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.collection.IsCollectionWithSize.hasSize;
import static org.hamcrest.collection.IsEmptyCollection.empty;
import static org.hamcrest.CoreMatchers.nullValue;

import java.lang.invoke.MethodHandles;
import java.net.URI;
import java.util.List;

import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.glassfish.jersey.client.ClientConfig;
import org.glassfish.jersey.client.authentication.HttpAuthenticationFeature;
import org.glassfish.jersey.logging.LoggingFeature;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

import acmemedical.entity.Physician;


@SuppressWarnings("unused")

@TestMethodOrder(MethodOrderer.MethodName.class)
public class ACMEMedicalSystemTest {
    private static final Class<?> _thisClaz = MethodHandles.lookup().lookupClass();
    private static final Logger logger = LogManager.getLogger(_thisClaz);

    static final String HTTP_SCHEMA = "http";
    static final String HOST = "localhost";
    static final int PORT = 8080;

    // Test fixture(s)
    static URI uri;
    static HttpAuthenticationFeature adminAuth;
    static HttpAuthenticationFeature userAuth;

    @BeforeAll
    public static void oneTimeSetUp() throws Exception {
        logger.debug("oneTimeSetUp");
        uri = UriBuilder
            .fromUri(APPLICATION_CONTEXT_ROOT + APPLICATION_API_VERSION)
            .scheme(HTTP_SCHEMA)
            .host(HOST)
            .port(PORT)
            .build();
        adminAuth = HttpAuthenticationFeature.basic(DEFAULT_ADMIN_USER, DEFAULT_ADMIN_USER_PASSWORD);
        userAuth = HttpAuthenticationFeature.basic(DEFAULT_USER, DEFAULT_USER_PASSWORD);
    }

    protected WebTarget webTarget;
    @BeforeEach
    public void setUp() {
        Client client = ClientBuilder.newClient().register(MyObjectMapperProvider.class).register(new LoggingFeature());
        webTarget = client.target(uri);
    }

    @Test
    public void test01_all_physicians_with_adminrole() throws JsonMappingException, JsonProcessingException {
        Response response = webTarget
            //.register(userAuth)
            .register(adminAuth)
            .path(PHYSICIAN_RESOURCE_NAME)
            .request()
            .get();
        assertThat(response.getStatus(), is(200));
        List<Physician> physicians = response.readEntity(new GenericType<List<Physician>>(){});
        assertThat(physicians, is(not(empty())));
        assertThat(physicians, hasSize(1));
    }
    /**
     * Test suite for CRUD operations and security checks on Physician entity.
     */
    @Test
    public void test01_getAllPhysicians_asAdmin() {
        Response response = webTarget
            .register(adminAuth)
            .path(PHYSICIAN_RESOURCE_NAME)
            .request()
            .get();
        assertThat(response.getStatus(), is(200));
        List<Physician> physicians = response.readEntity(new GenericType<List<Physician>>() {});
        assertThat(physicians, is(not(empty())));
    }

    /**
     * Test GET all physicians as USER role - should succeed but may be limited.
     */
    @Test
    public void test02_getAllPhysicians_asUser() {
        Response response = webTarget
            .register(userAuth)
            .path(PHYSICIAN_RESOURCE_NAME)
            .request()
            .get();
        assertThat(response.getStatus(), is(200));
        List<Physician> physicians = response.readEntity(new GenericType<List<Physician>>() {});
        assertThat(physicians, is(not(nullValue())));
    }

    /**
     * Test POST to create a new Physician - as ADMIN.
     */
    @Test
    public void test03_createPhysician_asAdmin() {
        Physician newPhysician = new Physician();
        newPhysician.setFirstName("Alice");
        newPhysician.setLastName("Roberts");

        Response response = webTarget
            .register(adminAuth)
            .path(PHYSICIAN_RESOURCE_NAME)
            .request()
            .post(jakarta.ws.rs.client.Entity.json(newPhysician));

        assertThat(response.getStatus(), is(200));
        Physician created = response.readEntity(Physician.class);
        assertThat(created.getId(), is(not(0)));
        assertThat(created.getFirstName(), is("Alice"));
        assertThat(created.getLastName(), is("Roberts"));
    }

    /**
     * Test POST to create a Physician as USER - should fail (unauthorized).
     */
    @Test
    public void test04_createPhysician_asUser_shouldFail() {
        Physician newPhysician = new Physician();
        newPhysician.setFirstName("Unauthorized");
        newPhysician.setLastName("User");

        Response response = webTarget
            .register(userAuth)
            .path(PHYSICIAN_RESOURCE_NAME)
            .request()
            .post(jakarta.ws.rs.client.Entity.json(newPhysician));

        // Assuming restricted access for USER role
        assertThat(response.getStatus(), is(not(200)));
    }

    /**
     * Test GET Physician by ID - assuming ID 1 exists.
     */
    @Test
    public void test05_getPhysicianById() {
        int idToTest = 1;
        Response response = webTarget
            .register(adminAuth)
            .path(PHYSICIAN_RESOURCE_NAME + "/" + idToTest)
            .request()
            .get();
        assertThat(response.getStatus(), is(200));
        Physician physician = response.readEntity(Physician.class);
        assertThat(physician.getId(), is(idToTest));
    }

    /**
     * Test PUT to update an existing Physician.
     */
    @Test
    public void test06_updatePhysician_asAdmin() {
        int idToUpdate = 1;

        Physician updatedPhysician = new Physician();
        updatedPhysician.setId(idToUpdate);
        updatedPhysician.setFirstName("Updated");
        updatedPhysician.setLastName("Name");

        Response response = webTarget
            .register(adminAuth)
            .path(PHYSICIAN_RESOURCE_NAME + "/" + idToUpdate)
            .request()
            .put(jakarta.ws.rs.client.Entity.json(updatedPhysician));

        assertThat(response.getStatus(), is(200));
        Physician updated = response.readEntity(Physician.class);
        assertThat(updated.getFirstName(), is("Updated"));
        assertThat(updated.getLastName(), is("Name"));
    }

    /**
     * Test DELETE physician by ID.
     */
    @Test
    public void test07_deletePhysician_asAdmin() {
        // First, create a physician to delete
        Physician tempPhysician = new Physician();
        tempPhysician.setFirstName("Delete");
        tempPhysician.setLastName("Me");

        Response postResp = webTarget
            .register(adminAuth)
            .path(PHYSICIAN_RESOURCE_NAME)
            .request()
            .post(jakarta.ws.rs.client.Entity.json(tempPhysician));
        Physician created = postResp.readEntity(Physician.class);
        int idToDelete = created.getId();

        // Now, delete
        Response response = webTarget
            .register(adminAuth)
            .path(PHYSICIAN_RESOURCE_NAME + "/" + idToDelete)
            .request()
            .delete();

        assertThat(response.getStatus(), is(200));
    }
    /**
     * Test GET all patients as ADMIN.
     */
    @Test
    public void test08_getAllPatients_asAdmin() {
        Response response = webTarget
            .register(adminAuth)
            .path("patient")
            .request()
            .get();
        assertThat(response.getStatus(), is(200));
        List<?> patients = response.readEntity(new GenericType<List<?>>() {});
        assertThat(patients, is(not(empty())));
    }

    /**
     * Test GET all patients as USER.
     */
    @Test
    public void test09_getAllPatients_asUser() {
        Response response = webTarget
            .register(userAuth)
            .path("patient")
            .request()
            .get();
        assertThat(response.getStatus(), is(200));
        List<?> patients = response.readEntity(new GenericType<List<?>>() {});
        assertThat(patients, is(not(nullValue())));
    }

    /**
     * Test POST create Patient as ADMIN.
     */
    @Test
    public void test10_createPatient_asAdmin() {
        var newPatient = new acmemedical.entity.Patient();
        newPatient.setFirstName("Jane");
        newPatient.setLastName("Smith");

        Response response = webTarget
            .register(adminAuth)
            .path("patient")
            .request()
            .post(jakarta.ws.rs.client.Entity.json(newPatient));

        assertThat(response.getStatus(), is(200));
        var created = response.readEntity(acmemedical.entity.Patient.class);
        assertThat(created.getId(), is(not(0)));
        assertThat(created.getFirstName(), is("Jane"));
        assertThat(created.getLastName(), is("Smith"));
    }

    /**
     * Test POST create Patient as USER — should fail.
     */
    @Test
    public void test11_createPatient_asUser_shouldFail() {
        var newPatient = new acmemedical.entity.Patient();
        newPatient.setFirstName("Eve");
        newPatient.setLastName("Doe");

        Response response = webTarget
            .register(userAuth)
            .path("patient")
            .request()
            .post(jakarta.ws.rs.client.Entity.json(newPatient));

        assertThat(response.getStatus(), is(not(200)));
    }

    
    /**
     * Test GET patient by ID.
     */
    @Test
    public void test13_getPatientById() {
        int id = 1;
        Response response = webTarget
            .register(adminAuth)
            .path("patient/" + id)
            .request()
            .get();
        assertThat(response.getStatus(), is(200));
        var patient = response.readEntity(acmemedical.entity.Patient.class);
        assertThat(patient.getId(), is(id));
    }

    
    
    /**
     * Test GET all Patients as ADMIN.
     */
    @Test
    public void test15_getAllPatients_asAdmin() {
        Response response = webTarget
            .register(adminAuth)
            .path("patient")
            .request()
            .get();
        assertThat(response.getStatus(), is(200));
        List<acmemedical.entity.Patient> patients = response.readEntity(new GenericType<List<acmemedical.entity.Patient>>() {});
        assertThat(patients, is(not(empty())));
    }

    /**
     * Test GET all Patients as USER (should be allowed).
     */
    @Test
    public void test16_getAllPatients_asUser() {
        Response response = webTarget
            .register(userAuth)
            .path("patient")
            .request()
            .get();
        assertThat(response.getStatus(), is(200));
        List<acmemedical.entity.Patient> patients = response.readEntity(new GenericType<List<acmemedical.entity.Patient>>() {});
        assertThat(patients, is(not(nullValue())));
    }

    

    /**
     * Test PUT to update an existing Patient.
     */
    @Test
    public void test18_updatePatient_asAdmin() {
        int idToUpdate = 1;

        var updatedPatient = new acmemedical.entity.Patient();
        updatedPatient.setId(idToUpdate);
        updatedPatient.setFirstName("Maria");
        updatedPatient.setLastName("Silva");

        Response response = webTarget
            .register(adminAuth)
            .path("patient/" + idToUpdate)
            .request()
            .put(jakarta.ws.rs.client.Entity.json(updatedPatient));

        assertThat(response.getStatus(), is(200));
        acmemedical.entity.Patient updated = response.readEntity(acmemedical.entity.Patient.class);
        assertThat(updated.getFirstName(), is("Maria"));
        assertThat(updated.getLastName(), is("Silva"));
    }

    
    

}

