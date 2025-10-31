package data.models;

import java.io.Serializable;
import java.util.List;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Errors implements Serializable
{

    @SerializedName("id")
    @Expose
    private List<String> id;
    private final static long serialVersionUID = 235145292340414287L;

    public Errors() {
    }

    public Errors(List<String> id) {
        super();
        this.id = id;
    }

    public List<String> getId() {
        return id;
    }

    public void setId(List<String> id) {
        this.id = id;
    }

}
