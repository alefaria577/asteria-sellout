import { useState, useEffect } from 'react';
import { API_URL } from '../utils/api';

export const FormularioVarejista = () => {
  const [produtos, setProdutos] = useState([]);
  const [status, setStatus] = useState({ loading: true, error: null, success: false });

  const [idVarejista, setIdVarejista] = useState(1);
  const [idProduto, setIdProduto] = useState('');
  const [quantidadeVendida, setQuantidadeVendida] = useState(0);
  const [valorTotalVenda, setValorTotalVenda] = useState(''); 
  const [dataVenda, setDataVenda] = useState(new Date().toISOString().split('T')[0]);

  useEffect(() => {
    const fetchProdutos = async () => {
      try {
        const response = await fetch(`${API_URL}/produtos`);
        if (!response.ok) {
          throw new Error('Falha ao buscar produtos da API');
        }
        const data = await response.json();
        setProdutos(data);
        if (data.length > 0) {
          setIdProduto(data[0].id);
        }
        setStatus({ loading: false, error: null, success: false });
      } catch (err) {
        setStatus({ loading: false, error: err.message, success: false });
      }
    };
    
    fetchProdutos();
  }, []);

  const handleSubmit = async (event) => {
    event.preventDefault();
    setStatus({ loading: true, error: null, success: false });

    const dadosParaEnviar = {
      idVarejista: Number(idVarejista),
      idProduto: Number(idProduto),
      quantidadeVendida: Number(quantidadeVendida),
      valorTotalVenda: valorTotalVenda ? Number(valorTotalVenda) : null,
      dataVenda: dataVenda 
    };

    try {
      const response = await fetch(`${API_URL}/dados-sellout`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify(dadosParaEnviar),
      });

      if (!response.ok) {
        throw new Error(`Erro na API: ${response.statusText}`);
      }

      setStatus({ loading: false, error: null, success: true });
      setQuantidadeVendida(0);
      setValorTotalVenda('');
      if (produtos.length > 0) setIdProduto(produtos[0].id);

    } catch (err) {
      setStatus({ loading: false, error: err.message, success: false });
    }
  };

  if (status.loading && produtos.length === 0) {
    return <div className="container mt-5"><p>Carregando produtos...</p></div>;
  }

  return (
    <div className="container mt-5">
      <h2>Formulário de Sell-Out (Varejista)</h2>
      <p>Insira os dados de vendas e estoque do dia.</p>
      
      {status.error && <div className="alert alert-danger">Erro ao enviar: {status.error}</div>}
      {status.success && <div className="alert alert-success">Dados cadastrados com sucesso!</div>}

      <form onSubmit={handleSubmit}>
        <div className="mb-3">
          <label htmlFor="varejista" className="form-label">ID do Varejista</label>
          <input 
            type="number" 
            className="form-control" 
            id="varejista" 
            value={idVarejista}
            onChange={(e) => setIdVarejista(e.target.value)}
            required 
          />
        </div>
        <div className="mb-3">
          <label htmlFor="produto" className="form-label">Produto</label>
          <select 
            className="form-select" 
            id="produto" 
            value={idProduto}
            onChange={(e) => setIdProduto(e.target.value)}
            required
          >
            {produtos.map(p => (
              <option key={p.id} value={p.id}>
                {p.nomeProduto} (SKU: {p.sku})
              </option>
            ))}
          </select>
        </div>
        <div className="mb-3">
          <label htmlFor="dataVenda" className="form-label">Data da Venda</label>
          <input 
            type="date" 
            className="form-control" 
            id="dataVenda" 
            value={dataVenda}
            onChange={(e) => setDataVenda(e.target.value)}
            required 
          />
        </div>
        <div className="mb-3">
          <label htmlFor="quantidade" className="form-label">Quantidade Vendida</label>
          <input 
            type="number" 
            className="form-control" 
            id="quantidade" 
            value={quantidadeVendida}
            onChange={(e) => setQuantidadeVendida(e.target.value)}
            min="0"
            required 
          />
        </div>
        <div className="mb-3">
          <label htmlFor="valorTotal" className="form-label">Valor Total da Venda (Opcional)</label>
          <input 
            type="number" 
            step="0.01"
            className="form-control" 
            id="valorTotal" 
            value={valorTotalVenda}
            onChange={(e) => setValorTotalVenda(e.target.value)}
            placeholder="Ex: 120.50"
          />
        </div>

        <button type="submit" className="btn btn-primary" disabled={status.loading}>
          {status.loading ? 'Enviando...' : 'Enviar Dados'}
        </button>
      </form>
    </div>
  );
}

export default FormularioVarejista