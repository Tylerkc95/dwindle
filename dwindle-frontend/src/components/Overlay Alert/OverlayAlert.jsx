import DeleteItemAlert from "./Alert Contents/DeleteItemAlert";

const OverlayAlert = ({
  overlayMenuData,
  setOverlayMenuData,
  overlayAlertData,
  setOverlayAlertData,
  itemData,
  setItemData,
}) => {
  const alertType = overlayAlertData.alertType;

  // Overlay alert contents if user tries to delete an item
  if (alertType === "delete-item") {
    return (
      <DeleteItemAlert
        overlayMenuData={overlayMenuData}
        setOverlayMenuData={setOverlayMenuData}
        overlayAlertData={overlayAlertData}
        setOverlayAlertData={setOverlayAlertData}
        itemData={itemData}
        setItemData={setItemData}
      />
    );
    
  } else if (alertType === "error") {
    return (
      <>
        <div className="overlay-backdrop"></div>
        <div className="overlay-alert">
          <h3>Something went wrong</h3>

          <p>{overlayAlertData.errorMessage}</p>

          <div className="overlay-alert-buttons">
            <button
              onClick={() =>
                setOverlayAlertData((prevData) => ({
                  ...prevData,
                  alertVisibility: false,
                  alertType: "",
                  errorMessage: "",
                }))
              }
            >
              Okay
            </button>
          </div>
        </div>
      </>
    );
  }
};
export default OverlayAlert;
