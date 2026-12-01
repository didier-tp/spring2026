package my.auto.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//@Getter @Setter
@ToString @NoArgsConstructor
public class SecurityParam {
    private String whiteList;  // avec valeurs séparées par ;

    public SecurityParam(String whiteList) {
        this.whiteList = whiteList;
    }

    public String getWhiteList() {
        return whiteList;
    }

    public void setWhiteList(String whiteList) {
        this.whiteList = whiteList;
    }
}
