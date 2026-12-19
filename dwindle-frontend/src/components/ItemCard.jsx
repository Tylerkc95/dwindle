import "./ItemCard.css";

const ItemCard = ({ item, onClick }) => {
  return (
    <div id={`${item.name}-card`} className="item-card" onClick={onClick}>
      <h2>{item.name}</h2>
            <h3>{item.project?.name??""}</h3>
            <h3>{item.progress??""}</h3>
            <h3>{item.tag??""}</h3>
            <h3>{item.action??""}</h3>
            <h3>{item.description??""}</h3>
    </div>
  );
};

export default ItemCard;
