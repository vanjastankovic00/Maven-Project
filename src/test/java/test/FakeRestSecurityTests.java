package test;

import calls.FakeRestAPI;
import data.models.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import test.common.TestBase;

import java.math.BigInteger;
import java.util.Random;

public class FakeRestSecurityTests extends TestBase {
    public SoftAssert softAssert =  new SoftAssert();

    @Test
    public void getUserById(){
        GetPublicUsersResponse[] getAllPublicUsersResponse = FakeRestAPI.getPublicUsersResponse();
        Random random =  new Random();
        int broj = -getAllPublicUsersResponse[random.nextInt(10)].getId();
        int errorCode = 404;
        String title = "Not Found";
        GetPublicUserErrorResponse getPublicUserErrorResponse = FakeRestAPI.getUserByIdError(broj);
        Assert.assertEquals(getPublicUserErrorResponse.getStatus(), errorCode, "Error code 404 for invalid id");
        Assert.assertEquals(getPublicUserErrorResponse.getTitle(), title, "Error title is matching title Not Found");
    }

    @Test
    public void getActivitiesById(){
        GetPublicAuthorsResponse[] getPublicAuthorsResponse = FakeRestAPI.getPublicAuthorsResponse();
        Random random =  new Random();
        int broj = -getPublicAuthorsResponse[random.nextInt(10)].getId();
        int errorCode = 404;
        String title = "Not Found";
        GetPublicActivitiesErrorResponse getPublicActivitiesErrorResponse = FakeRestAPI.getActivitiesError(broj);
        Assert.assertEquals(getPublicActivitiesErrorResponse.getStatus(), errorCode, "Error code 404 for invalid id");
        Assert.assertEquals(getPublicActivitiesErrorResponse.getTitle(), title, "Error title is matching title Not Found");
    }

    @Test
    public void deleteUserByIdError(){
        Random random =  new Random();
        long broj = 10_000_000_000L + (long)(Math.random() * (100_000_000_000L - 10_000_000_000L));
        int errorCode = 400;
        String title = "One or more validation errors occurred.";
        DeleteUserErrorResponse deleteUserErrorResponse =  FakeRestAPI.deleteUserError(broj);
        Assert.assertEquals(deleteUserErrorResponse.getStatus(), errorCode, "Error code 400 for invalid id");
        Assert.assertEquals(deleteUserErrorResponse.getTitle(), title, "Error title is matching title One or more validation errors occurred.");
        System.out.println("Error is: " + deleteUserErrorResponse.getErrors().getId());
    }

    @Test
    public void putUserError(){
        GetPublicUsersResponse[] getAllPublicUsersResponse = FakeRestAPI.getPublicUsersResponse();
        Random random =  new Random();
        int broj = getAllPublicUsersResponse[random.nextInt(10)].getId();
        int errorCode = 400;
        String title = "One or more validation errors occurred.";
        PutUserErrorRequest putUserErrorRequest = new PutUserErrorRequest(11, 123, "Nesto123");
        PutUserErrorResponse putUserErrorResponse = FakeRestAPI.putUserError(broj, putUserErrorRequest);

        Assert.assertEquals(putUserErrorResponse.getStatus(), errorCode, "Error code 400 for invalid id");
        Assert.assertEquals(putUserErrorResponse.getTitle(), title, "Error title is matching title One or more validation errors occurred.");
        System.out.println("Error is: " + putUserErrorResponse.getErrors().get$UserName());

    }

    @Test
    public void getBooksErrorById(){
        Random random =  new Random();
        int broj = -random.nextInt(10);
        int errorCode = 404;
        String title = "Not Found";
        GetPublicBooksErrorResponse getPublicBooksErrorResponse = FakeRestAPI.getBooksError(broj);
        Assert.assertEquals(getPublicBooksErrorResponse.getStatus(), errorCode, "Error code 404 for invalid id");
        Assert.assertEquals(getPublicBooksErrorResponse.getTitle(), title, "Error title is matching title Not Found");
    }

}
