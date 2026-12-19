import { useState, use } from "react";
import "./Dashboard.css";
import NewItemButton from "../components/NewItemButton.jsx";
import OverlayMenu from "../components/Overlay Menu/OverlayMenu.jsx";
import OverlayAlert from "../components/Overlay Alert/OverlayAlert.jsx";
import ItemDisplay from "../components/ItemDisplay.jsx";
import Sidebar from "../components/Sidebar.jsx";
import { DataContext } from "../context/DataContext.jsx";

const Dashboard = () => {
  const { isLoading, allItems } = use(DataContext);

  const [overlayMenuData, setOverlayMenuData] = useState({
    menuVisibility: false,
    menuType: "",
    menuItem: "",
  });

  const [overlayAlertData, setOverlayAlertData] = useState({
    alertVisibility: false,
    alertType: "",
    alertItem: "",
    errorMessage:"",
  });

  const [viewBy, setViewBy] = useState("all-items");

  if (isLoading) {
    return <p>Loading...</p>;
  }

  return (
    <div id="dashboard-page">
      <Sidebar
        setOverlayMenuData={setOverlayMenuData}
        viewBy={viewBy}
        setViewBy={setViewBy}
      />

      {overlayMenuData.menuVisibility && (
        <OverlayMenu
          overlayMenuData={overlayMenuData}
          setOverlayMenuData={setOverlayMenuData}
          overlayAlertData={overlayAlertData}
          setOverlayAlertData={setOverlayAlertData}
        />
      )}

      {overlayAlertData.alertVisibility && (
        <OverlayAlert
          overlayMenuData={overlayMenuData}
          setOverlayMenuData={setOverlayMenuData}
          overlayAlertData={overlayAlertData}
          setOverlayAlertData={setOverlayAlertData}
        />
      )}

      <main id="view-pane" className="pane">
        {allItems.length === 0 ? (
          "You have no items saved."
        ) : (
          <ItemDisplay
            setOverlayMenuData={setOverlayMenuData}
            viewBy={viewBy}
            displayType="card"
          />
        )}

        <NewItemButton
          overlayMenuData={overlayMenuData}
          setOverlayMenuData={setOverlayMenuData}
        />
      </main>
    </div>
  );
};

export default Dashboard;
