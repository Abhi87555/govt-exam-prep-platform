package com.jack.sparrow.govt_exam_prep.exception;

public class GovtExamPrepException extends RuntimeException{

    private GovtExamPrepError govtExamPrepError;

    public GovtExamPrepException(String message) {
        super(message);
        this.govtExamPrepError = new GovtExamPrepError(message);
    }

    public GovtExamPrepException(String message, Throwable cause) {
        super(message, cause);
        if (cause instanceof GovtExamPrepException) {
            this.govtExamPrepError = new GovtExamPrepError(message, ((GovtExamPrepException) cause).getError());
        } else {
            this.govtExamPrepError = new GovtExamPrepError(message, new GovtExamPrepError(cause.getMessage()));
        }
    }

    public GovtExamPrepError getError() {
        return govtExamPrepError;
    }

    public void setError(GovtExamPrepError govtExamPrepError) {
        this.govtExamPrepError = govtExamPrepError;
    }
}
