package com.onegamematkafun.appm.appm.responseclass;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class DataRupayexInitiate {

    @Expose
    @SerializedName("message")
    String message;

    @Expose
    @SerializedName("code")
    String code;

    @Expose
    @SerializedName("status")
    String status;

    @Expose
    @SerializedName("data")
    Data data;

    public static class Data {
        @Expose
        @SerializedName("payment_url")
        String payment_url;

        @Expose
        @SerializedName("order_id")
        String order_id;

        public String getPaymentUrl() {
            return payment_url;
        }

        public String getOrderId() {
            return order_id;
        }
    }

    public String getMessage() {
        return message;
    }

    public String getCode() {
        return code;
    }

    public String getStatus() {
        return status;
    }

    public Data getData() {
        return data;
    }
}
