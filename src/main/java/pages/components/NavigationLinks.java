package pages.components;


public enum NavigationLinks {

    SIGN_IN("sign-in"),
    HOME("home"),
    CART("cart");

    private String link;

    NavigationLinks(String link) {
        this.link = link;
    }

    @Override
    public String toString() {
        return link;
    }
}
