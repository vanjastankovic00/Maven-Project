package calls;

import common.GsonFunctions;
import common.RestAssuredFunctions;
import data.models.*;

public class FakeRestAPI {
    public static PostUserTestResponse createUser(PostUserTestRequest postUserRequest){
        return GsonFunctions.parseSuccessResponseToModel(RestAssuredFunctions.post("api/v1/Users", postUserRequest), PostUserTestResponse.class);
    }

    public static GetPublicUsersResponse[] getPublicUsersResponse(){
        return GsonFunctions.parseSuccessResponseToModel(RestAssuredFunctions.get("api/v1/Users"), GetPublicUsersResponse[].class);
    }

    public static GetPublicUsersResponse getUserById(int broj){
        return GsonFunctions.parseSuccessResponseToModel(RestAssuredFunctions.get("api/v1/Users/" + broj), GetPublicUsersResponse.class);
    }

    public static PutUserTestResponse putUser(int broj, PutUserTestRequest putUserTestRequest){
        return GsonFunctions.parseSuccessResponseToModel(RestAssuredFunctions.put("api/v1/Users/" + broj, putUserTestRequest), PutUserTestResponse.class);
    }

    public static GetPublicAuthorsResponse[] getPublicAuthorsResponse(){
        return GsonFunctions.parseSuccessResponseToModel(RestAssuredFunctions.getAuthors("api/v1/Authors"), GetPublicAuthorsResponse[].class);
    }
    public static GetPublicUserErrorResponse getUserByIdError(int broj){
        return GsonFunctions.parseErrorResponseToModel(RestAssuredFunctions.get("api/v1/Users/" + broj), GetPublicUserErrorResponse.class);
    }
    public static DeleteUserErrorResponse deleteUserError(long broj){
        return GsonFunctions.parseErrorResponseToModel(RestAssuredFunctions.deleteUser("api/v1/Users/" + broj), DeleteUserErrorResponse.class);
    }

    public static PutUserErrorResponse putUserError(int broj, PutUserErrorRequest putUserErrorRequest){
        return GsonFunctions.parseErrorResponseToModel(RestAssuredFunctions.put("api/v1/Users/" + broj, putUserErrorRequest), PutUserErrorResponse.class);
    }
    public static GetPublicActivitiesErrorResponse getActivitiesError(int broj){
        return GsonFunctions.parseErrorResponseToModel(RestAssuredFunctions.getAuthors("api/v1/Authors/" + broj), GetPublicActivitiesErrorResponse.class);
    }
    public static GetPublicBooksErrorResponse getBooksError(int broj){
        return GsonFunctions.parseErrorResponseToModel(RestAssuredFunctions.get("api/v1/Books/" + broj), GetPublicBooksErrorResponse.class);
    }

}
