package CreditCalculator;

public class CalculatorLogic {
    public void dataAnalyze(String type, String principalStr, String periodsStr, String interestStr, String paymentStr) {
        if (!"annuity".equals(type) && !"diff".equals(type)) {
            System.out.println("Incorrect parameters");
            return;
        }
        Double interestPct = parsePositive(interestStr);
        if (interestPct == null) {
            System.out.println("Incorrect parameters");
            return;
        }
        Double principal = parseOptionalPositive(principalStr);
        Double payment = parseOptionalPositive(paymentStr);
        Integer periods = parseOptionalPositiveInt(periodsStr);

        if (isInvalid(principalStr, principal) || isInvalid(paymentStr, payment) || isInvalidInt(periodsStr, periods)) {
            System.out.println("Incorrect parameters");
            return;
        }

        double i = interestPct / 1200.0;

        if ("diff".equals(type)) {
            if (payment != null || principal == null || periods == null) {
                System.out.println("Incorrect parameters");
                return;
            }
            calculateDiff(principal, periods, i);
            return;
        }

        int present = (principal != null ? 1 : 0) + (payment != null ? 1 : 0) + (periods != null ? 1 : 0);
        if (present != 2) {
            System.out.println("Incorrect parameters");
            return;
        }

        if (payment == null) {
            calculateAnnuityPayment(principal, periods, i);
        } else if (principal == null) {
            calculatePrincipal(payment, periods, i);
        } else {
            calculatePeriods(principal, payment, i);
        }
    }

    private void calculateDiff(double principal, int periods, double i) {
        long total = 0;
        for (int m = 1; m <= periods; m++) {
            double dm = principal / periods + i * (principal - (principal * (m - 1)) / periods);
            long rounded = (long) Math.ceil(dm);
            total += rounded;
            System.out.println("Month " + m + ": payment is " + rounded);
        }
        long overpayment = total - Math.round(principal);
        System.out.println("Overpayment = " + overpayment);
    }

    private void calculateAnnuityPayment(double principal, int periods, double i) {
        double factor = Math.pow(1 + i, periods);
        long annuity = (long) Math.ceil(principal * (i * factor) / (factor - 1));
        System.out.println("Your annuity payment = " + annuity + "!");
        System.out.println("Overpayment = " + (annuity * periods - Math.round(principal)));
    }

    private void calculatePrincipal(double payment, int periods, double i) {
        double factor = Math.pow(1 + i, periods);
        long principal = (long) Math.floor(payment / ((i * factor) / (factor - 1)));
        System.out.println("Your loan principal = " + principal + "!");
        System.out.println("Overpayment = " + (Math.round(payment * periods) - principal));
    }

    private void calculatePeriods(double principal, double payment, double i) {
        if (payment <= i * principal) {
            System.out.println("Incorrect parameters");
            return;
        }
        int n = (int) Math.ceil(Math.log(payment / (payment - i * principal)) / Math.log(1 + i));
        System.out.println(formatDuration(n));
        System.out.println("Overpayment = " + Math.round(payment * n - principal));
    }

    private String formatDuration(int totalMonths) {
        int years = totalMonths / 12;
        int months = totalMonths % 12;
        if (years > 0 && months > 0) {
            return "It will take " + years + (years == 1 ? " year" : " years")
                    + " and " + months + (months == 1 ? " month" : " months") + " to repay this loan!";
        }
        if (years > 0) {
            return "It will take " + years + (years == 1 ? " year" : " years") + " to repay this loan!";
        }
        return "It will take " + months + (months == 1 ? " month" : " months") + " to repay this loan!";
    }

    private Double parsePositive(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            double v = Double.parseDouble(value);
            return v > 0 ? v : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Double parseOptionalPositive(String value) {
        if (value == null) {
            return null;
        }
        return parsePositive(value);
    }

    private Integer parseOptionalPositiveInt(String value) {
        if (value == null) {
            return null;
        }
        try {
            int v = Integer.parseInt(value);
            return v > 0 ? v : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private boolean isInvalid(String raw, Double parsed) {
        return raw != null && parsed == null;
    }

    private boolean isInvalidInt(String raw, Integer parsed) {
        return raw != null && parsed == null;
    }
}
