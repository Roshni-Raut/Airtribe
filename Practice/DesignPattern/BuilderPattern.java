package DesignPattern;

public class BuilderPattern {
    public static class HttpRequest {
        // Required
        private final String method;
        private final String url;
        // Optional
        private String body;
        private int timeoutSeconds;
        private boolean followRedirects;
        private String authToken;

        private HttpRequest(Builder b) {
            this.method = b.method;
            this.url = b.url;
            this.body = b.body;
            this.timeoutSeconds = b.timeoutSeconds;
            this.followRedirects = b.followRedirects;
            this.authToken = b.authToken;
        }

        public static class Builder {
            // Required
            private final String method;
            private final String url;
            // Optional
            private String body;
            private int timeoutSeconds;
            private boolean followRedirects;
            private String authToken;

            public Builder(String method, String url){
                this.method = method;
                this.url = url;
            }

            public Builder body(String body){
                this.body= body;
                return this;
            }

            public Builder timeoutSeconds(int timeoutSeconds){
                this.timeoutSeconds= timeoutSeconds;
                return this;
            }

            public Builder followRedirects(boolean followRedirects){
                this.followRedirects= followRedirects;
                return this;
            }

            public Builder authToken(String authToken){
                this.authToken= authToken;
                return this;
            }

            public HttpRequest build(){
                return new HttpRequest(this);
            }
        }
    }

    public static void main(String[] args) {
        HttpRequest req= new HttpRequest.Builder("GET","https://google.com")
        .body("content")
        .timeoutSeconds(3)
        .followRedirects(true)
        .authToken("bearer token")
        .build();
    }
}
