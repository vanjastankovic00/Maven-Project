package data.models;

import java.io.Serializable;
import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ErrorsUser implements Serializable
{

    @SerializedName("$.userName")
    @Expose
    private List<String> $UserName;
    private final static long serialVersionUID = 6118835476182575549L;

    /**
     * No args constructor for use in serialization
     *
     */
    public ErrorsUser() {
    }

    public ErrorsUser(List<String> $UserName) {
        super();
        this.$UserName = $UserName;
    }

    public List<String> get$UserName() {
        return $UserName;
    }

    public void set$UserName(List<String> $UserName) {
        this.$UserName = $UserName;
    }

}
