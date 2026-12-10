import { useState, useEffect } from 'react';
import { API_URL } from '../utils/api';

export const DashboardIndustria = () => {
    const [vendas, setVendas] = useState([]); 
    const [produtos, setProdutos] = useState([]); 
    const [status, setStatus] = useState({ loading: true, error: null });

    const mapaNomesProdutos = new Map(produtos.map(p => [p.id, p.nomeProduto]));

    useEffect(() => {
        const fetchData = async () => {
            setStatus({ loading: true, error: null });
            try {
                const resVendas = await fetch(`${API_URL}/dados-sellout`);
                if (!resVendas.ok) {
                    throw new Error(`Falha ao buscar vendas (Erro ${resVendas.status})`);
                }
                const dadosVendas = await resVendas.json();
                
                const resProdutos = await fetch(`${API_URL}/produtos`);
                if (!resProdutos.ok) {
                    throw new Error(`Falha ao buscar produtos (Erro ${resProdutos.status})`);
                }
                const dadosProdutos = await resProdutos.json();

                setVendas(dadosVendas);
                setProdutos(dadosProdutos);
                setStatus({ loading: false, error: null }); // Sucesso

            } catch (err) {
                setStatus({ loading: false, error: err.message }); // Falha
            }
        };

        fetchData();
    }, []); 

    const totalVendasUnidades = vendas.reduce((acc, v) => acc + v.quantidadeVendida, 0);
    const totalVendasValor = vendas.reduce((acc, v) => acc + (v.valorTotalVenda || 0), 0);

    if (status.loading) {
        return <div className="container mt-5"><p>Carregando dashboard...</p></div>;
    }

    if (status.error) {
        return <div className="container mt-5 alert alert-danger">Erro: {status.error} (Tente atualizar a página)</div>;
    }
    
    return (
        <div className="container mt-5">
            <h2 className="mb-4">Dashboard de Inteligência (Indústria)</h2>
            <h3 className="mt-5">Indicadores Chave (Total)</h3>
            <div className="row">
                <div className="col-md-4">
                    <div className="card text-white bg-primary mb-3">
                        <div className="card-header">Total de Registros de Venda</div>
                        <div className="card-body">
                            <h4 className="card-title">{vendas.length}</h4>
                        </div>
                    </div>
                </div>
                <div className="col-md-4">
                    <div className="card text-white bg-success mb-3">
                        <div className="card-header">Total Unidades Vendidas</div>
                        <div className="card-body">
                            <h4 className="card-title">{totalVendasUnidades}</h4>
                        </div>
                    </div>
                </div>
                <div className="col-md-4">
                    <div className="card text-white bg-dark mb-3">
                        <div className="card-header">Valor Total Vendido (R$)</div>
                        <div className="card-body">
                            <h4 className="card-title">R$ {totalVendasValor.toFixed(2)}</h4>
                        </div>
                    </div>
                </div>
            </div>

            <h3 className="mt-5">Últimos Registros de Sell-Out</h3>
            <table className="table table-striped">
                <thead>
                    <tr>
                        <th scope="col">Data Venda</th>
                        <th scope="col">Produto</th>
                        <th scope="col">Qtd.</th>
                        <th scope="col">Valor Total</th>
                        <th scope="col">Varejista (ID)</th>
                        <th scope="col">Método</th>
                    </tr>
                </thead>
                <tbody>
                    {vendas.slice(0, 10).map(venda => (
                        <tr key={venda.id}>
                            <td>{new Date(venda.dataVenda).toLocaleDateString('pt-BR', {timeZone: 'UTC'})}</td>
                            <td>{mapaNomesProdutos.get(venda.idProduto) || `ID ${venda.idProduto}`}</td>
                            <td>{venda.quantidadeVendida}</td>
                            <td>R$ {(venda.valorTotalVenda || 0).toFixed(2)}</td>
                            <td>{venda.idVarejista}</td>
                            <td><span className="badge bg-secondary">{venda.metodoColeta}</span></td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}

export default DashboardIndustria