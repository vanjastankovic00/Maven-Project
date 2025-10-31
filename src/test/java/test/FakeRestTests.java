package test;

import calls.FakeRestAPI;
import data.models.*;
import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import test.common.TestBase;

import java.util.Random;

public class FakeRestTests extends TestBase {
    public SoftAssert softAssert = new SoftAssert();

    @Test
    public void postUserTest(){
        PostUserTestRequest postUserRequest = new PostUserTestRequest(11, "Vanja", "nesto123");
        PostUserTestResponse postUserResponse = FakeRestAPI.createUser(postUserRequest);

        Assert.assertTrue(!postUserResponse.getUserName().isEmpty(), "User name is not empty");
        Assert.assertEquals(postUserRequest.getUserName(), postUserResponse.getUserName(), "Sent userName matches response userName.");
        Assert.assertEquals(postUserRequest.getPassword(), postUserResponse.getPassword(), "Sent password matches response password");
        Assert.assertEquals(postUserRequest.getId(), postUserResponse.getId(), "Sent id matches response id");
    }
    @Test
    public void getListOfUsers(){
        GetPublicUsersResponse[] getPublicUsersResponse = FakeRestAPI.getPublicUsersResponse();
        for(int i = 0; i < getPublicUsersResponse.length; i++){
            softAssert.assertTrue(!getPublicUsersResponse[i].getUserName().isEmpty(), "Name is not empty!");
            softAssert.assertTrue(!getPublicUsersResponse[i].getPassword().isEmpty(), "Password is not empty!");
        }
        softAssert.assertAll();
    }
    @Test
    public void getListOfAuthors(){
        GetPublicAuthorsResponse[] getPublicAuthorsResponse = FakeRestAPI.getPublicAuthorsResponse();
        for(int i = 0; i < getPublicAuthorsResponse.length; i++){
            softAssert.assertTrue(!getPublicAuthorsResponse[i].getFirstName().isEmpty(), "First name is not empty!");
            softAssert.assertTrue(!getPublicAuthorsResponse[i].getLastName().isEmpty(), "Last name is not empty!");
        }
        softAssert.assertAll();
    }

    @Test
    public void getUserById(){
        //Proverava se hardkodiranih 10 podataka jer ne moze da se dodaju novi podaci pa mora tako ovog puta
        GetPublicUsersResponse[] getAllPublicUsersResponse = FakeRestAPI.getPublicUsersResponse();
        Random random =  new Random();
        int broj = getAllPublicUsersResponse[random.nextInt(10)].getId();
        GetPublicUsersResponse getPublicUsersResponse = FakeRestAPI.getUserById(broj);
        Assert.assertEquals(getPublicUsersResponse.getId(), getAllPublicUsersResponse[broj-1].getId(), "Id matches with List of Users!");
    }
    @Test
    public void putUserTest(){
        GetPublicUsersResponse[] getAllPublicUsersResponse = FakeRestAPI.getPublicUsersResponse();
        Random random =  new Random();
        int broj = getAllPublicUsersResponse[random.nextInt(10)].getId();

        PutUserTestRequest putUserTestRequest = new PutUserTestRequest(11, "VanjaTest", "NestoTest123");
        PutUserTestResponse putUserTestResponse =  FakeRestAPI.putUser(broj, putUserTestRequest);

        Assert.assertTrue(!putUserTestResponse.getUserName().isEmpty(), "User name is not empty");
        Assert.assertEquals(putUserTestRequest.getUserName(), putUserTestResponse.getUserName(), "Sent userName matches response userName.");
        Assert.assertEquals(putUserTestRequest.getPassword(), putUserTestResponse.getPassword(), "Sent password matches response password.");
        Assert.assertEquals(putUserTestRequest.getId(), putUserTestResponse.getId(), "Sent id matches response id.");
    }
}
