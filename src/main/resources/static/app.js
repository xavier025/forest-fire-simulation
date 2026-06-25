
document
    .getElementById("runBtn")
    .addEventListener("click", loadSimulation);

async function loadSimulation() {

    const response = await fetch("/api/simulation/run");

    const simulation = await response.json();
	
	console.log(simulation);
	
	document.getElementById("gridInfo").textContent = `Grille : ${simulation.width} × ${simulation.height}`;

	document.getElementById("probabilityInfo").textContent = `Propagation : ${(simulation.spreadProbability * 100).toFixed(0)} %`;

    renderSteps(simulation.steps)	

}	

function renderSteps(steps) {

    const container = document.getElementById("stepsContainer");
	
	document.getElementById("summary").textContent = `Simulation terminée en ${steps.length - 1} étapes`;

    container.innerHTML = "";

    steps.forEach((step, index) => {

        const stepDiv = document.createElement("div");

        stepDiv.className = "step";

        const title = document.createElement("div");
		

		title.className = "step-title";
		
		let stepLabel;
		let stepInfo;
		
		if (index === 0) {
		    stepLabel = "État initial";
			stepInfo = `${step.burningCellCount} foyer${step.burningCellCount > 1 ? "s" : ""}`;
		}
		else if (index === steps.length - 1 && step.burningCellCount === 0) {
		    stepLabel = `Étape ${index}`;
			stepInfo = "Extinction complète";
		}
		else {
		    stepLabel = `Étape ${index}`;
			stepInfo = `${step.burningCellCount} foyer${step.burningCellCount > 1 ? "s" : ""}`;
		}

		title.innerHTML =
		    `
		        <div class="step-number">
		            ${stepLabel}
		        </div>
		        <div class="step-count">
		            ${stepInfo}
		        </div>
		    `;

        stepDiv.appendChild(title);

        const grid = buildGrid(step.cellGrid);

        stepDiv.appendChild(grid);

        container.appendChild(stepDiv);
    });
}

function buildGrid(cells) {

    const grid = document.createElement("div");

    grid.className = "grid";

	grid.style.gridTemplateColumns = `repeat(${cells[0].length}, 14px)`;

    cells.forEach(row => {

        row.forEach(cellState => {

            const cell = document.createElement("div");

            cell.classList.add("cell");

            switch (cellState) {

                case "FOREST":
                    cell.classList.add("forest");
                    break;

                case "BURNING":
                    cell.classList.add("burning");
                    break;

                case "ASH":
                    cell.classList.add("ash");
                    break;
            }

            grid.appendChild(cell);
        });
    });

    return grid;
}