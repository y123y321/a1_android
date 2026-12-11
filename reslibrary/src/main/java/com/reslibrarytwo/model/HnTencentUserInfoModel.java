package com.reslibrarytwo.model;

public class HnTencentUserInfoModel extends BaseResponseModel {


    /**
     * d : {"faceId":"tx0a2885f99d05f66d51e9d5494de430","agreementNo":"196","openApiAppId":"TIDAtHlS","openApiNonce":"b79313b7dba242b7282a589a3c02ee5d","openApiUserId":"397","openApiSign":"QsnosDajaJ1QmufEHFt7OrrcrxKKBcnJkubd08zvzucbjF05TnyREgidrYtpRvu5","result":{"code":"0","msg":"请求成功","bizSeqNo":"21071610001184436317594921891830","result":{"bizSeqNo":"21071610001184436317594921891830","transactionTime":"20210716175949","orderNo":"196","faceId":"tx0a2885f99d05f66d51e9d5494de430","success":false},"transactionTime":"20210716175949","flg":true}}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        /**
         * faceId : tx0a2885f99d05f66d51e9d5494de430
         * agreementNo : 196
         * openApiAppId : TIDAtHlS
         * openApiNonce : b79313b7dba242b7282a589a3c02ee5d
         * openApiUserId : 397
         * openApiSign : QsnosDajaJ1QmufEHFt7OrrcrxKKBcnJkubd08zvzucbjF05TnyREgidrYtpRvu5
         * result : {"code":"0","msg":"请求成功","bizSeqNo":"21071610001184436317594921891830","result":{"bizSeqNo":"21071610001184436317594921891830","transactionTime":"20210716175949","orderNo":"196","faceId":"tx0a2885f99d05f66d51e9d5494de430","success":false},"transactionTime":"20210716175949","flg":true}
         */

        private String faceId;
        private String agreementNo;
        private String openApiAppId;
        private String openApiNonce;
        private String openApiUserId;
        private String openApiSign;
        private String keyLicence;
        private ResultBeanX result;

        public String getKeyLicence() {
            return keyLicence;
        }

        public void setKeyLicence(String keyLicence) {
            this.keyLicence = keyLicence;
        }

        public String getFaceId() {
            return faceId;
        }

        public void setFaceId(String faceId) {
            this.faceId = faceId;
        }

        public String getAgreementNo() {
            return agreementNo;
        }

        public void setAgreementNo(String agreementNo) {
            this.agreementNo = agreementNo;
        }

        public String getOpenApiAppId() {
            return openApiAppId;
        }

        public void setOpenApiAppId(String openApiAppId) {
            this.openApiAppId = openApiAppId;
        }

        public String getOpenApiNonce() {
            return openApiNonce;
        }

        public void setOpenApiNonce(String openApiNonce) {
            this.openApiNonce = openApiNonce;
        }

        public String getOpenApiUserId() {
            return openApiUserId;
        }

        public void setOpenApiUserId(String openApiUserId) {
            this.openApiUserId = openApiUserId;
        }

        public String getOpenApiSign() {
            return openApiSign;
        }

        public void setOpenApiSign(String openApiSign) {
            this.openApiSign = openApiSign;
        }

        public ResultBeanX getResultX() {
            return result;
        }

        public void setResultX(ResultBeanX resultX) {
            this.result = resultX;
        }

        public static class ResultBeanX {
            /**
             * code : 0
             * msg : 请求成功
             * bizSeqNo : 21071610001184436317594921891830
             * result : {"bizSeqNo":"21071610001184436317594921891830","transactionTime":"20210716175949","orderNo":"196","faceId":"tx0a2885f99d05f66d51e9d5494de430","success":false}
             * transactionTime : 20210716175949
             * flg : true
             */

            private String code;
            private String msg;
            private String bizSeqNo;
            private ResultBean result;
            private String transactionTime;
            private boolean flg;

            public String getCode() {
                return code;
            }

            public void setCode(String code) {
                this.code = code;
            }

            public String getMsg() {
                return msg;
            }

            public void setMsg(String msg) {
                this.msg = msg;
            }

            public String getBizSeqNo() {
                return bizSeqNo;
            }

            public void setBizSeqNo(String bizSeqNo) {
                this.bizSeqNo = bizSeqNo;
            }

            public ResultBean getResultX() {
                return result;
            }

            public void setResultX(ResultBean resultX) {
                this.result = resultX;
            }

            public String getTransactionTime() {
                return transactionTime;
            }

            public void setTransactionTime(String transactionTime) {
                this.transactionTime = transactionTime;
            }

            public boolean isFlg() {
                return flg;
            }

            public void setFlg(boolean flg) {
                this.flg = flg;
            }

            public static class ResultBean {
                /**
                 * bizSeqNo : 21071610001184436317594921891830
                 * transactionTime : 20210716175949
                 * orderNo : 196
                 * faceId : tx0a2885f99d05f66d51e9d5494de430
                 * success : false
                 */

                private String bizSeqNo;
                private String transactionTime;
                private String orderNo;
                private String faceId;
                private boolean success;

                public String getBizSeqNo() {
                    return bizSeqNo;
                }

                public void setBizSeqNo(String bizSeqNo) {
                    this.bizSeqNo = bizSeqNo;
                }

                public String getTransactionTime() {
                    return transactionTime;
                }

                public void setTransactionTime(String transactionTime) {
                    this.transactionTime = transactionTime;
                }

                public String getOrderNo() {
                    return orderNo;
                }

                public void setOrderNo(String orderNo) {
                    this.orderNo = orderNo;
                }

                public String getFaceId() {
                    return faceId;
                }

                public void setFaceId(String faceId) {
                    this.faceId = faceId;
                }

                public boolean isSuccess() {
                    return success;
                }

                public void setSuccess(boolean success) {
                    this.success = success;
                }

                @Override
                public String toString() {
                    return "ResultBean{" +
                            "bizSeqNo='" + bizSeqNo + '\'' +
                            ", transactionTime='" + transactionTime + '\'' +
                            ", orderNo='" + orderNo + '\'' +
                            ", faceId='" + faceId + '\'' +
                            ", success=" + success +
                            '}';
                }
            }
        }

        @Override
        public String toString() {
            return "DBean{" +
                    "faceId='" + faceId + '\'' +
                    ", agreementNo='" + agreementNo + '\'' +
                    ", openApiAppId='" + openApiAppId + '\'' +
                    ", openApiNonce='" + openApiNonce + '\'' +
                    ", openApiUserId='" + openApiUserId + '\'' +
                    ", openApiSign='" + openApiSign + '\'' +
                    ", keyLicence='" + keyLicence + '\'' +
                    ", result=" + result +
                    '}';
        }
    }
}
