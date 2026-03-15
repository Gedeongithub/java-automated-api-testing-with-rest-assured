package tests;

import org.testng.annotations.*;
import payloads.ContactPayload;
import services.ContactService;
import utils.AuthUtil;
import utils.TestDataStore;

public class CreateContactTest {

    @Test
    public void addContact(){
        AuthUtil.registerUser();
//        String token = AuthUtil.generateToken("g@gmail.com","1234567890");
        ContactPayload contactPayload = new ContactPayload();

        contactPayload.setFirstName("Umuringa1");
        contactPayload.setLastName("Miller");
        contactPayload.setBirthdate("2000-02-02");
        contactPayload.setEmail("umuringa4@gmail.com");
        contactPayload.setPhone("0792324453");
        contactPayload.setStreet1("KG123");
        contactPayload.setStreet2("Apt. 5");
        contactPayload.setCity("Kigali");
        contactPayload.setStateProvince("Kigali");
        contactPayload.setPostalCode("A1A1A1");
        contactPayload.setCountry("Rwanda");

//        var contactId = ContactService.createContact(token,contactPayload);
//        TestDataStore.contactId = contactId;
//        System.out.println("Contact ID: "+contactId);
    }
}
