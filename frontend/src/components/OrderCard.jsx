export default function OrderCard({ order }) {
  const statusColors = {
    PENDING: 'bg-yellow-500/10 text-yellow-400 border-yellow-500/20',
    CONFIRMED: 'bg-green-500/10 text-green-400 border-green-500/20',
    CANCELLED: 'bg-red-500/10 text-red-400 border-red-500/20',
  };

  return (
    <div className="bg-slate-800 rounded-lg p-6 border border-slate-700 hover:border-indigo-500 transition-colors">
      <div className="flex items-start justify-between mb-4">
        <div>
          <h3 className="text-lg font-semibold text-white">{order.productName}</h3>
          <p className="text-sm text-gray-400">Order #{order.orderNumber?.slice(0, 8)}</p>
        </div>
        <span className={`px-3 py-1 rounded-full text-xs font-medium border ${statusColors[order.status]}`}>
          {order.status}
        </span>
      </div>
      <div className="space-y-2">
        <div className="flex justify-between text-sm">
          <span className="text-gray-400">Customer:</span>
          <span className="text-white">{order.customerName}</span>
        </div>
        <div className="flex justify-between text-sm">
          <span className="text-gray-400">Email:</span>
          <span className="text-white">{order.customerEmail}</span>
        </div>
        <div className="flex justify-between text-sm">
          <span className="text-gray-400">Product Code:</span>
          <span className="text-white">{order.productCode}</span>
        </div>
        <div className="flex justify-between text-sm">
          <span className="text-gray-400">Quantity:</span>
          <span className="text-white">{order.quantity}</span>
        </div>
        <div className="flex justify-between text-sm">
          <span className="text-gray-400">Price:</span>
          <span className="text-white">${order.price}</span>
        </div>
        <div className="flex justify-between text-sm font-semibold pt-2 border-t border-slate-700">
          <span className="text-gray-400">Total:</span>
          <span className="text-indigo-400">${order.totalAmount}</span>
        </div>
      </div>
    </div>
  );
}
