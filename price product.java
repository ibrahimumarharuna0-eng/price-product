// Simple console version
function calculateProfit() {
    // Get input from user
    let costPrice = parseFloat(prompt("Enter the cost price of the product:"));
    let salePrice = parseFloat(prompt("Enter the sale price of the product:"));
    let quantity = parseInt(prompt("Enter the quantity:"));
    
    // Validate inputs
    if (isNaN(costPrice) || isNaN(salePrice) || isNaN(quantity)) {
        console.log("Please enter valid numbers!");
        return;
    }
    
    // Calculate profit
    let totalCost = costPrice * quantity;
    let totalRevenue = salePrice * quantity;
    let profit = totalRevenue - totalCost;
    let profitPerUnit = salePrice - costPrice;
    
    // Display results
    console.log("\n=== PRODUCT PROFIT CALCULATION ===");
    console.log(`Cost Price per item: $${costPrice.toFixed(2)}`);
    console.log(`Sale Price per item: $${salePrice.toFixed(2)}`);
    console.log(`Quantity: ${quantity}`);
    console.log(`Total Cost: $${totalCost.toFixed(2)}`);
    console.log(`Total Revenue: $${totalRevenue.toFixed(2)}`);
    console.log(`Profit per unit: $${profitPerUnit.toFixed(2)}`);
    console.log(`Total Profit: $${profit.toFixed(2)}`);
    
    if (profit > 0) {
        console.log("✅ You made a PROFIT!");
    } else if (profit < 0) {
        console.log("❌ You made a LOSS!");
    } else {
        console.log("⚖️ You broke even (no profit, no loss)");
    }
}

// Run the program
calculateProfit();
