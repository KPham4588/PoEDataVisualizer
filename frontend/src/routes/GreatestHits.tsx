// src/routes/GreatestHits.tsx
import '../css/GreatestHits.css';
import '../css/FontsAndColor.css';
import { createFileRoute } from '@tanstack/react-router';
import DefaultAreaChart from "../DefaultAreaChart.tsx";

function GreatestHits() {
    return (
        <div className="greatest-hits background-black">
            <h1 className={"white"} style={{ textAlign: "center" }}>Best Sellers of All Time</h1>

            <div className="row">
                <div className="small-row">
                    <div className="image-container">
                        <img src={"/assets/Divine_Orb_inventory_icon.png"} alt={"Divine Orb"} />
                    </div>
                    <div className="text-container">
                        <h1 className={"white"}>
                            Divine Orbs
                        </h1>
                    </div>
                </div>

                <div className="chart-container" style={{ textAlign: "center", alignItems: "center" }}>
                    <DefaultAreaChart/>
                </div>
            </div>
        </div>
    );
}

export const Route = createFileRoute('/GreatestHits')({
    component: GreatestHits
});