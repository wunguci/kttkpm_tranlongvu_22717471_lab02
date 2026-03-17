package iuh.fit.tax_calculation_system;

import iuh.fit.tax_calculation_system.decorator.BasePrice;
import iuh.fit.tax_calculation_system.decorator.LuxuryTaxDecorator;
import iuh.fit.tax_calculation_system.decorator.TaxComponent;
import iuh.fit.tax_calculation_system.decorator.VATDecorator;
import iuh.fit.tax_calculation_system.state.LuxuryProductState;
import iuh.fit.tax_calculation_system.state.ProductContext;
import iuh.fit.tax_calculation_system.strategy.TaxContext;
import iuh.fit.tax_calculation_system.strategy.VATStrategy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TaxCalculationSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaxCalculationSystemApplication.class, args);

        System.out.println("\n=== TAX SYSTEM ===");

        double price = 100;

        // state pattern
        ProductContext product = new ProductContext();
        product.setState(new LuxuryProductState());
        price = product.apply(price);

        // strategy pattern
        TaxContext tax = new TaxContext();
        tax.setStrategy(new VATStrategy());
        price = tax.execute(price);

        // decorator pattern
        TaxComponent finalTax = new LuxuryTaxDecorator(
                new VATDecorator(
                        new BasePrice()
                )
        );
        price = finalTax.applyTax(price);

        System.out.println("Giá cuối cùng: " + price);
    }
}
